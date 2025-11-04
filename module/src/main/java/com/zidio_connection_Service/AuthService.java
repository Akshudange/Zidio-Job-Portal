package com.zidio_connection_Service;

import com.zidio_connection_DTO.*;
import com.zidio_connection_Entity.User;
import com.zidio_connection_Repository.BlockListedTokenRepository;
import com.zidio_connection_Repository.UserRepository;
import com.zidio_connection_Security.JWTUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authmanage;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private BlockListedTokenRepository blockListedTokenRepo;

    @Autowired
    private EmailService emailService;


    public User register (UserDTO dto){

        User user = new User();

        user.setUserName(dto.getUserName());
        user.setUserEmail(dto.getUserEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());

        return userRepo.save(user);

    }

    public User login (String userName , String password){

        User user = userRepo.findByUserName(userName).orElseThrow(()-> new CsrfException("Invalid userName or password"));
        if(!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Inalid credential");
        }
        return user;
    }


    public AuthResponseDTO login(LoginRequestDTO dto){

        Authentication authentication = authmanage
                .authenticate(new UsernamePasswordAuthenticationToken(dto.getUserEmail(),dto.getPassword()));

        UserDetails users = (UserDetails) authentication.getPrincipal();
        String token = jwtUtil.generateToken(authentication);

        return new AuthResponseDTO(token,"Token got ctreated");
    }

    public String forgotpassword(ForgotPasswordRequestDTO request) {

        Optional<User> usersOpt = userRepo.findByUserEmail(request.getUserEmail());

        if (usersOpt.isEmpty()) { // fix condition
            throw new RuntimeException("User not found");
        }

        User user = usersOpt.get();
        String token = UUID.randomUUID().toString();

        user.setResetToken(token);
        user.setResetTokenExpire(LocalDateTime.now().plusMinutes(10));
        userRepo.save(user);

        String resetPasswordLink = "https://reset-password?token=" + token;

        // ✅ Create DTO
        EmailRequestDTO emailRequest = new EmailRequestDTO();
        emailRequest.setTo(user.getUserEmail());
        emailRequest.setSubject("Password Reset Request");
        emailRequest.setBody("Click the link to reset your password: " + resetPasswordLink);

        // ✅ Pass the DTO
        emailService.sendEmail(emailRequest);

        return "Reset password link has been sent to your registered email: " + user.getUserEmail();
    }

    public String resetPassword(ResetPasswordRequestDTO dto){
        User user = userRepo.findByResetToken(dto.getToken()).orElseThrow(()-> new RuntimeException("Invalid or expiry token"));

        if (user.getResetTokenExpire()== null || user.getResetTokenExpire().isBefore(LocalDateTime.now())){
            throw new RuntimeException("Reset Token expired ");
        }

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        user.setResetToken(null);
        user.setResetTokenExpire(null);
        userRepo.save(user);

        return "Password Reset Successfully";
    }

}

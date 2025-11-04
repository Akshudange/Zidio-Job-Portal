package com.jobPortal.Service;


import com.jobPortal.DTD.UserDTO;
import com.jobPortal.Entity.User;
import com.jobPortal.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfException;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authManager;

    public User register (UserDTO dto){
        User user = new User();

        user.setUserName(dto.userName);
        user.setUserEmail(dto.userEmail);
        user.setPassword(passwordEncoder.encode(dto.password));
        user.setRole(dto.role);

        return userRepo.save(user);
    }


    public User Login(String userName , String password){
        User user =userRepo.findByUserName(userName).orElseThrow(() -> new CsrfException("Invalid username or Password"));
        if (!passwordEncoder.matches(password,user.getPassword())){
            throw new RuntimeException("Invalid credentials");
        }
        return user;
    }



}

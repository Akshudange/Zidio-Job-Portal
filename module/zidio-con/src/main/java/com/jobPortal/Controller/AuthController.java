package com.jobPortal.Controller;


import com.jobPortal.DTD.UserDTO;
import com.jobPortal.Entity.User;
import com.jobPortal.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<User>register(@RequestBody UserDTO dto){
        return ResponseEntity.ok(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<User>login(@RequestParam String userName, @RequestParam String password){
        return ResponseEntity.ok(authService.Login(userName,password));
    }

}

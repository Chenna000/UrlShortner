package com.urlShortnerBackEnd.controller;

import com.urlShortnerBackEnd.dtos.LoginRequest;
import com.urlShortnerBackEnd.dtos.RegisterRequest;
import com.urlShortnerBackEnd.models.User;
import com.urlShortnerBackEnd.repository.UserRepository;
import com.urlShortnerBackEnd.service.UserDetailsServiceImpl;
import com.urlShortnerBackEnd.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private UserService userService;
    private UserRepository userRepository;
    @PostMapping("/register")
    public ResponseEntity<?>registerUser(@RequestBody RegisterRequest registerRequest){
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(registerRequest.getPassword());
        user.setEmail(registerRequest.getEmail());
        user.setRole("ROLE_USER");
        userService.registerUser(user);
        return ResponseEntity.ok("User registered successfully");
    }


    @PostMapping("/login")
    public ResponseEntity<?>loginUser(@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(userService.loginUser(loginRequest));
    }
}

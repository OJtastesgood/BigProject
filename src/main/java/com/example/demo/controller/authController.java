package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.webauthn.api.AuthenticatorResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.user;
import com.example.demo.services.authService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/auth")
public class authController {
    @Autowired
    private authService authService;

    @PostMapping("/register")
    public ResponseEntity<user> register(@RequestBody user user){
        user savedUser = authService.registerUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    } 
    @PostMapping("/login")
    public ResponseEntity<AuthenticatorResponse> login(@RequestBody AuthRequest req ){
        return 
    }
    
}

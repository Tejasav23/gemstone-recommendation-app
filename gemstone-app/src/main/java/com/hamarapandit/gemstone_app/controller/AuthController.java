package com.hamarapandit.gemstone_app.controller;

import com.hamarapandit.gemstone_app.dto.JwtResponse;
import com.hamarapandit.gemstone_app.dto.LoginRequest;
import com.hamarapandit.gemstone_app.dto.SignupRequest;
import com.hamarapandit.gemstone_app.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public String signup(@RequestBody SignupRequest request) {

        return authService.signup(request);
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {

        return authService.login(request);
    }
}
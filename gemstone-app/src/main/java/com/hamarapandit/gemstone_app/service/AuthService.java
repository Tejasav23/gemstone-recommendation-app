package com.hamarapandit.gemstone_app.service;

import com.hamarapandit.gemstone_app.dto.CreateAdminRequest;
import com.hamarapandit.gemstone_app.dto.JwtResponse;
import com.hamarapandit.gemstone_app.dto.LoginRequest;
import com.hamarapandit.gemstone_app.dto.SignupRequest;
import com.hamarapandit.gemstone_app.entity.User;
import com.hamarapandit.gemstone_app.enums.Role;
import com.hamarapandit.gemstone_app.jwt.JwtService;
import com.hamarapandit.gemstone_app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public String signup(SignupRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            return "Username already exists";
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        userRepository.save(user);

        return "User registered successfully";
    }

    public JwtResponse login(LoginRequest request) {

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user.getUsername());

        return new JwtResponse(token, user.getUsername(), user.getRole());
    }

    public String createAdmin(CreateAdminRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            return "Username already exists";
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ADMIN);

        userRepository.save(user);

        return "Admin created successfully";
    }
}

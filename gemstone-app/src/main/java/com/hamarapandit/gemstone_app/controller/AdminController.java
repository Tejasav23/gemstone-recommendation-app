package com.hamarapandit.gemstone_app.controller;

import com.hamarapandit.gemstone_app.dto.CreateAdminRequest;
import com.hamarapandit.gemstone_app.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AuthService authService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public String createAdmin(@RequestBody CreateAdminRequest request) {

        return authService.createAdmin(request);
    }
}

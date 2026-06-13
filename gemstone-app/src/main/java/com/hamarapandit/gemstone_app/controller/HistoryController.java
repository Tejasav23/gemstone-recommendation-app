package com.hamarapandit.gemstone_app.controller;

import com.hamarapandit.gemstone_app.dto.HistoryResponse;
import com.hamarapandit.gemstone_app.service.HistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/history")
public class HistoryController {

    @Autowired
    private HistoryService historyService;

    @GetMapping
    public List<HistoryResponse> getUserHistory(Authentication authentication) {

        return historyService.getUserHistory(authentication.getName());
    }

    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<HistoryResponse> getAllHistory() {

        return historyService.getAllHistory();
    }
}

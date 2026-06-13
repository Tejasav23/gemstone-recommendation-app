package com.hamarapandit.gemstone_app.controller;

import com.hamarapandit.gemstone_app.dto.RecommendationRequest;
import com.hamarapandit.gemstone_app.dto.RecommendationResponse;
import com.hamarapandit.gemstone_app.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RecommendationController {

    @Autowired
    private RecommendationService recommendationService;

    @PostMapping("/recommend")
    public RecommendationResponse recommend(
            Authentication authentication,
            @RequestBody RecommendationRequest request) {

        return recommendationService.recommend(
                authentication.getName(),
                request
        );
    }
}

package com.hamarapandit.gemstone_app.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RecommendationRequest {

    private String userName;
    private LocalDate birthDate;
}
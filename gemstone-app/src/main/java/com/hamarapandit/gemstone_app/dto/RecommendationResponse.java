package com.hamarapandit.gemstone_app.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RecommendationResponse {

    private String zodiacSign;
    private String gemstone;
    private String color;
    private String planet;
    private String benefits;
}
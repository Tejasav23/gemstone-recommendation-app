package com.hamarapandit.gemstone_app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class RecommendationHistory {

    @Id
    @GeneratedValue
    private Long id;

    private String userName;

    private LocalDate birthDate;

    private String zodiacSign;

    private String gemstone;
}
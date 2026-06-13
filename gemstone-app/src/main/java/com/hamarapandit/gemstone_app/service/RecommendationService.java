package com.hamarapandit.gemstone_app.service;

import com.hamarapandit.gemstone_app.dto.RecommendationRequest;
import com.hamarapandit.gemstone_app.dto.RecommendationResponse;
import com.hamarapandit.gemstone_app.entity.Gemstone;
import com.hamarapandit.gemstone_app.repository.GemstoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class RecommendationService {

    @Autowired
    private GemstoneRepository gemstoneRepository;

    @Autowired
    private HistoryService historyService;

    public RecommendationResponse recommend(
            String username,
            RecommendationRequest request) {

        String zodiac = getZodiac(request.getBirthDate());
        Gemstone gemstone = gemstoneRepository.findByZodiacSign(zodiac)
                .orElseThrow(() ->
                        new RuntimeException("Gemstone not found for zodiac: " + zodiac));

        historyService.saveHistory(
                username,
                request.getBirthDate(),
                zodiac,
                gemstone.getName()
        );

        RecommendationResponse response = new RecommendationResponse();
        response.setZodiacSign(zodiac);
        response.setGemstone(gemstone.getName());
        response.setColor(gemstone.getColor());
        response.setPlanet(gemstone.getPlanet());
        response.setBenefits(gemstone.getBenefits());

        return response;
    }

    private String getZodiac(LocalDate dob) {

        int month = dob.getMonthValue();
        int day = dob.getDayOfMonth();

        if ((month == 3 && day >= 21) || (month == 4 && day <= 19)) {
            return "Aries";
        }
        if ((month == 4 && day >= 20) || (month == 5 && day <= 20)) {
            return "Taurus";
        }
        if ((month == 5 && day >= 21) || (month == 6 && day <= 20)) {
            return "Gemini";
        }
        if ((month == 6 && day >= 21) || (month == 7 && day <= 22)) {
            return "Cancer";
        }
        if ((month == 7 && day >= 23) || (month == 8 && day <= 22)) {
            return "Leo";
        }
        if ((month == 8 && day >= 23) || (month == 9 && day <= 22)) {
            return "Virgo";
        }
        if ((month == 9 && day >= 23) || (month == 10 && day <= 22)) {
            return "Libra";
        }
        if ((month == 10 && day >= 23) || (month == 11 && day <= 21)) {
            return "Scorpio";
        }
        if ((month == 11 && day >= 22) || (month == 12 && day <= 21)) {
            return "Sagittarius";
        }
        if ((month == 12 && day >= 22) || (month == 1 && day <= 19)) {
            return "Capricorn";
        }
        if ((month == 1 && day >= 20) || (month == 2 && day <= 18)) {
            return "Aquarius";
        }

        return "Pisces";
    }
}

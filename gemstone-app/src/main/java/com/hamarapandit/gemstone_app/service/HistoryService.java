package com.hamarapandit.gemstone_app.service;

import com.hamarapandit.gemstone_app.dto.HistoryResponse;
import com.hamarapandit.gemstone_app.entity.RecommendationHistory;
import com.hamarapandit.gemstone_app.repository.RecommendationHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoryService {

    @Autowired
    private RecommendationHistoryRepository historyRepository;

    public List<HistoryResponse> getUserHistory(String username) {

        return historyRepository.findByUserName(username)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<HistoryResponse> getAllHistory() {

        return historyRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void saveHistory(
            String username,
            java.time.LocalDate birthDate,
            String zodiacSign,
            String gemstone) {

        RecommendationHistory history = new RecommendationHistory();
        history.setUserName(username);
        history.setBirthDate(birthDate);
        history.setZodiacSign(zodiacSign);
        history.setGemstone(gemstone);

        historyRepository.save(history);
    }

    private HistoryResponse toResponse(RecommendationHistory history) {

        HistoryResponse response = new HistoryResponse();
        response.setId(history.getId());
        response.setUserName(history.getUserName());
        response.setBirthDate(history.getBirthDate());
        response.setZodiacSign(history.getZodiacSign());
        response.setGemstone(history.getGemstone());

        return response;
    }
}

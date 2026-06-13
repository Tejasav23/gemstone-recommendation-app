package com.hamarapandit.gemstone_app.repository;

import com.hamarapandit.gemstone_app.entity.RecommendationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecommendationHistoryRepository
        extends JpaRepository<RecommendationHistory, Long> {

    List<RecommendationHistory> findByUserName(String userName);

    List<RecommendationHistory> findByZodiacSign(String zodiacSign);
}

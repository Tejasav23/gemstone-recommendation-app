package com.hamarapandit.gemstone_app.repository;

import com.hamarapandit.gemstone_app.entity.Gemstone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GemstoneRepository extends JpaRepository<Gemstone, Long> {

    Optional<Gemstone> findByZodiacSign(String zodiacSign);

    Optional<Gemstone> findByName(String name);
}
package com.hamarapandit.gemstone_app.config;

import com.hamarapandit.gemstone_app.entity.Gemstone;
import com.hamarapandit.gemstone_app.entity.User;
import com.hamarapandit.gemstone_app.enums.Role;
import com.hamarapandit.gemstone_app.repository.GemstoneRepository;
import com.hamarapandit.gemstone_app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private GemstoneRepository gemstoneRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        seedGemstones();
        seedDefaultAdmin();
    }

    private void seedGemstones() {

        if (gemstoneRepository.count() > 0) {
            return;
        }

        saveGemstone("Aries", "Ruby", "Red", "Mars", "Courage and vitality");
        saveGemstone("Taurus", "Emerald", "Green", "Venus", "Prosperity and harmony");
        saveGemstone("Gemini", "Pearl", "White", "Mercury", "Communication and clarity");
        saveGemstone("Cancer", "Moonstone", "White", "Moon", "Emotional balance and intuition");
        saveGemstone("Leo", "Peridot", "Gold", "Sun", "Confidence and leadership");
        saveGemstone("Virgo", "Sapphire", "Blue", "Mercury", "Wisdom and focus");
        saveGemstone("Libra", "Opal", "White", "Venus", "Balance and harmony");
        saveGemstone("Scorpio", "Topaz", "Yellow", "Mars", "Strength and transformation");
        saveGemstone("Sagittarius", "Turquoise", "Blue", "Jupiter", "Luck and adventure");
        saveGemstone("Capricorn", "Garnet", "Red", "Saturn", "Discipline and success");
        saveGemstone("Aquarius", "Amethyst", "Purple", "Saturn", "Creativity and peace");
        saveGemstone("Pisces", "Aquamarine", "Blue", "Jupiter", "Calm and spiritual growth");
    }

    private void saveGemstone(
            String zodiacSign,
            String name,
            String color,
            String planet,
            String benefits) {

        Gemstone gemstone = new Gemstone();
        gemstone.setZodiacSign(zodiacSign);
        gemstone.setName(name);
        gemstone.setColor(color);
        gemstone.setPlanet(planet);
        gemstone.setBenefits(benefits);

        gemstoneRepository.save(gemstone);
    }

    private void seedDefaultAdmin() {

        if (userRepository.existsByUsername("admin")) {
            return;
        }

        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole(Role.ADMIN);

        userRepository.save(admin);
    }
}

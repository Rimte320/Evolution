package com.evolution.club_evolution.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.evolution.club_evolution.entity.User;
import com.evolution.club_evolution.repository.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
public void run(String... args) {

    if (userRepository.count() == 0) {

        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRole("ADMIN");
        admin.setNama("Administrator");
        userRepository.save(admin);

        User coach = new User();
        coach.setUsername("coach");
        coach.setPassword(passwordEncoder.encode("coach123"));
        coach.setRole("COACH");
        coach.setNama("Coach Evolution");
        userRepository.save(coach);

        User player = new User();
        player.setUsername("player");
        player.setPassword(passwordEncoder.encode("player123"));
        player.setRole("PLAYER");
        player.setNama("Player Evolution");
        userRepository.save(player);

        System.out.println("Default users berhasil dibuat");
        }
    }
}
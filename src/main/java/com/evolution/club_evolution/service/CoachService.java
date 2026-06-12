package com.evolution.club_evolution.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evolution.club_evolution.entity.Coach;
import com.evolution.club_evolution.repository.CoachRepository;

@Service
public class CoachService {

    @Autowired
    private CoachRepository coachRepository;

    // Untuk CoachController
    public List<Coach> getAllCoach() {
        return coachRepository.findAll();
    }

    // Untuk DashboardController
    public List<Coach> getAllCoaches() {
        return coachRepository.findAll();
    }

    // Simpan coach
    public Coach saveCoach(Coach coach) {
        return coachRepository.save(coach);
    }

    // Cari coach berdasarkan id
    public Coach getCoachById(Long id) {
        return coachRepository.findById(id).orElse(null);
    }

    // Hapus coach
    public void deleteCoach(Long id) {
        coachRepository.deleteById(id);
    }
}
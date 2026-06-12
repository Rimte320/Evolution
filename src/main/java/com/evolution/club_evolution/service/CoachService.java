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

    public List<Coach> getAllCoach() {
        return coachRepository.findAll();
    }

    public List<Coach> getAllCoaches() {
        return coachRepository.findAll();
    }

    public Coach saveCoach(Coach coach) {
        return coachRepository.save(coach);
    }

    public Coach getCoachById(Long id) {
        return coachRepository.findById(id).orElse(null);
    }

    public List<Coach> searchCoach(String keyword) {
        return coachRepository.findByNamaContainingIgnoreCase(keyword);
    }

    public void deleteCoach(Long id) {
        coachRepository.deleteById(id);
    }
}
package com.evolution.club_evolution.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.evolution.club_evolution.repository.CoachRepository;
import com.evolution.club_evolution.service.PlayerService;

@Controller
public class DashboardController {

    @Autowired
    private PlayerService playerService;

    @Autowired
    private CoachRepository coachRepository;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalPlayer",
                playerService.getAllPlayers().size());

        model.addAttribute("totalCoach",
                coachRepository.count());

        model.addAttribute("players",
                playerService.getAllPlayers());

        return "dashboard";
    }
}
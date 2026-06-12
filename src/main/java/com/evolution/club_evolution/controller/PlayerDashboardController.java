package com.evolution.club_evolution.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PlayerDashboardController {

    @GetMapping("/player/dashboard")
    public String playerDashboard() {
        return "player-dashboard";
    }
}
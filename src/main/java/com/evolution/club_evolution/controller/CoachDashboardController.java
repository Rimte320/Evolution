package com.evolution.club_evolution.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CoachDashboardController {

    @GetMapping("/coach/dashboard")
    public String coachDashboard() {
        return "coach-dashboard";
    }
}
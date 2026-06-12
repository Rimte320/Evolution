package com.evolution.club_evolution.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.evolution.club_evolution.service.AttendanceService;
import com.evolution.club_evolution.service.CoachService;
import com.evolution.club_evolution.service.MatchService;
import com.evolution.club_evolution.service.PlayerService;
import com.evolution.club_evolution.service.StatisticService;

@Controller
public class DashboardController {

    @Autowired
    private PlayerService playerService;

    @Autowired
    private CoachService coachService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private MatchService matchService;

    @Autowired
    private StatisticService statisticService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalPlayer",
                playerService.getAllPlayers().size());

        model.addAttribute("totalCoach",
                coachService.getAllCoaches().size());

        model.addAttribute("totalAttendance",
                attendanceService.getAllAttendances().size());

        model.addAttribute("totalMatch",
                matchService.getAllMatches().size());

        model.addAttribute("totalStatistic",
                statisticService.getAllStatistics().size());

        return "dashboard";
    }
}
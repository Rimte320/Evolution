package com.evolution.club_evolution.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.evolution.club_evolution.entity.Statistic;
import com.evolution.club_evolution.service.MatchService;
import com.evolution.club_evolution.service.PlayerService;
import com.evolution.club_evolution.service.StatisticService;

@Controller
@RequestMapping("/statistics")
public class StatisticController {

    @Autowired
    private StatisticService statisticService;

    @Autowired
    private PlayerService playerService;

    @Autowired
    private MatchService matchService;

    @GetMapping
    public String listStatistics(Model model) {

        model.addAttribute("statistics",
                statisticService.getAllStatistics());

        return "statistic-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("statistic",
                new Statistic());

        model.addAttribute("players",
                playerService.getAllPlayers());

        model.addAttribute("matches",
                matchService.getAllMatches());

        return "statistic-form";
    }

    @PostMapping("/save")
    public String saveStatistic(
            @ModelAttribute Statistic statistic) {

        statisticService.saveStatistic(statistic);

        return "redirect:/statistics";
    }

    @GetMapping("/edit/{id}")
    public String editStatistic(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("statistic",
                statisticService.getStatisticById(id));

        model.addAttribute("players",
                playerService.getAllPlayers());

        model.addAttribute("matches",
                matchService.getAllMatches());

        return "statistic-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteStatistic(@PathVariable Long id) {

        statisticService.deleteStatistic(id);

        return "redirect:/statistics";
    }
}
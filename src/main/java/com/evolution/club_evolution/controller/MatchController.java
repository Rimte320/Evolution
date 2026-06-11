package com.evolution.club_evolution.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.evolution.club_evolution.entity.Match;
import com.evolution.club_evolution.service.MatchService;

@Controller
@RequestMapping("/matches")
public class MatchController {

    @Autowired
    private MatchService matchService;

    @GetMapping
    public String listMatches(Model model) {

        model.addAttribute("matches",
                matchService.getAllMatches());

        return "match-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("match", new Match());

        return "match-form";
    }

    @PostMapping("/save")
    public String saveMatch(@ModelAttribute Match match) {

        matchService.saveMatch(match);

        return "redirect:/matches";
    }

    @GetMapping("/edit/{id}")
    public String editMatch(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("match",
                matchService.getMatchById(id));

        return "match-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteMatch(@PathVariable Long id) {

        matchService.deleteMatch(id);

        return "redirect:/matches";
    }
}
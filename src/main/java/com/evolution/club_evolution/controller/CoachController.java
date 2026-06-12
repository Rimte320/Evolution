package com.evolution.club_evolution.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.evolution.club_evolution.entity.Coach;
import com.evolution.club_evolution.service.CoachService;

@Controller
@RequestMapping("/coach")
public class CoachController {

    @Autowired
    private CoachService coachService;

    @GetMapping
    public String listCoach(
            @RequestParam(required = false) String keyword,
            Model model) {

        if (keyword != null && !keyword.isEmpty()) {

            model.addAttribute(
                    "coaches",
                    coachService.searchCoach(keyword));

        } else {

            model.addAttribute(
                    "coaches",
                    coachService.getAllCoach());
        }

        model.addAttribute("keyword", keyword);

        return "coach-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("coach", new Coach());

        return "coach-form";
    }

    @PostMapping("/save")
    public String saveCoach(@ModelAttribute Coach coach) {

        coachService.saveCoach(coach);

        return "redirect:/coach";
    }

    @GetMapping("/edit/{id}")
    public String editCoach(
            @PathVariable Long id,
            Model model) {

        model.addAttribute(
                "coach",
                coachService.getCoachById(id));

        return "coach-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCoach(
            @PathVariable Long id) {

        coachService.deleteCoach(id);

        return "redirect:/coach";
    }
}
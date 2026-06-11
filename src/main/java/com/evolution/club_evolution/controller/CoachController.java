package com.evolution.club_evolution.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.evolution.club_evolution.entity.Coach;
import com.evolution.club_evolution.service.CoachService;

@Controller
@RequestMapping("/coach")
public class CoachController {

    @Autowired
    private CoachService coachService;

    // Tampilkan daftar coach
    @GetMapping
    public String listCoach(Model model) {
        model.addAttribute("coaches", coachService.getAllCoach());
        return "coach-list";
    }

    // Form tambah coach
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("coach", new Coach());
        return "coach-form";
    }

    // Simpan coach
    @PostMapping("/save")
    public String saveCoach(@ModelAttribute Coach coach) {
        coachService.saveCoach(coach);
        return "redirect:/coach";
    }

    // Form edit coach
    @GetMapping("/edit/{id}")
    public String editCoach(@PathVariable Long id, Model model) {
        model.addAttribute("coach", coachService.getCoachById(id));
        return "coach-form";
    }

    // Hapus coach
    @GetMapping("/delete/{id}")
    public String deleteCoach(@PathVariable Long id) {
        coachService.deleteCoach(id);
        return "redirect:/coach";
    }
}
package com.evolution.club_evolution.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.evolution.club_evolution.entity.Attendance;
import com.evolution.club_evolution.service.AttendanceService;
import com.evolution.club_evolution.service.PlayerService;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private PlayerService playerService;

    @GetMapping
public String listAttendance(Model model) {

    model.addAttribute("attendances",
            attendanceService.getAllAttendances());

    Authentication auth =
            SecurityContextHolder.getContext().getAuthentication();

    String role =
            auth.getAuthorities().iterator().next().getAuthority();

    model.addAttribute("role", role);

    return "attendance-list";
}

    @GetMapping("/new")
    public String showCreateForm(Model model) {

        model.addAttribute("attendance",
                new Attendance());

        model.addAttribute("players",
                playerService.getAllPlayers());

        return "attendance-form";
    }

    @PostMapping("/save")
    public String saveAttendance(
            @ModelAttribute Attendance attendance) {

        attendanceService.saveAttendance(attendance);

        return "redirect:/attendance";
    }

    @GetMapping("/edit/{id}")
    public String editAttendance(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("attendance",
                attendanceService.getAttendanceById(id));

        model.addAttribute("players",
                playerService.getAllPlayers());

        return "attendance-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteAttendance(
            @PathVariable Long id) {

        attendanceService.deleteAttendance(id);

        return "redirect:/attendance";
    }
}
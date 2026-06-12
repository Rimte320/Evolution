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

import com.evolution.club_evolution.entity.Player;
import com.evolution.club_evolution.service.PlayerService;

@Controller
@RequestMapping("/players")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    // Tampilkan daftar player
  @GetMapping
public String listPlayers(
        @RequestParam(required = false) String keyword,
        Model model) {

    if (keyword != null && !keyword.isEmpty()) {

        model.addAttribute(
                "players",
                playerService.searchPlayer(keyword));

    } else {

        model.addAttribute(
                "players",
                playerService.getAllPlayers());
    }

    model.addAttribute("keyword", keyword);

    return "player-list";
}

    // Form tambah player
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("player", new Player());
        return "player-form";
    }

    // Simpan player
    @PostMapping("/save")
    public String savePlayer(@ModelAttribute Player player) {

        System.out.println("===== DATA PLAYER =====");
        System.out.println("ID = " + player.getId());
        System.out.println("Nama = " + player.getNama());

        playerService.savePlayer(player);

        return "redirect:/players";
    }

    // Form edit player
    @GetMapping("/edit/{id}")
    public String editPlayer(@PathVariable Long id, Model model) {

        Player player = playerService.getPlayerById(id);

        System.out.println("===== EDIT PLAYER =====");
        System.out.println("ID = " + player.getId());
        System.out.println("Nama = " + player.getNama());

        model.addAttribute("player", player);

        return "player-form";
    }

    // Hapus player
    @GetMapping("/delete/{id}")
    public String deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id);
        return "redirect:/players";
    }
}
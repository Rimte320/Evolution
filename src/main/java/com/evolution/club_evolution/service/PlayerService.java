package com.evolution.club_evolution.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.evolution.club_evolution.entity.Player;
import com.evolution.club_evolution.repository.PlayerRepository;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    // Ambil semua data player
    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    // Simpan player baru atau update player
    public Player savePlayer(Player player) {
        return playerRepository.save(player);
    }

    // Cari player berdasarkan ID
    public Player getPlayerById(Long id) {
        return playerRepository.findById(id).orElse(null);
    }

    public List<Player> searchPlayer(String keyword) {
    return playerRepository.findByNamaContainingIgnoreCase(keyword);
    }


    // Hapus player
    public void deletePlayer(Long id) {
        playerRepository.deleteById(id);
    }

    // Hitung total player
    public long countPlayers() {
        return playerRepository.count();
    }
}
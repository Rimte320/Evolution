package com.evolution.club_evolution.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evolution.club_evolution.entity.Player;

public interface PlayerRepository extends JpaRepository<Player, Long> {

}
package com.evolution.club_evolution.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evolution.club_evolution.entity.Match;

public interface MatchRepository extends JpaRepository<Match, Long> {

}
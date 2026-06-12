package com.evolution.club_evolution.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evolution.club_evolution.entity.Coach;

public interface CoachRepository extends JpaRepository<Coach, Long> {

    List<Coach> findByNamaContainingIgnoreCase(String nama);

}
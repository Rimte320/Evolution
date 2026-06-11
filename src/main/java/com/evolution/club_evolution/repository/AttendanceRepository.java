package com.evolution.club_evolution.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evolution.club_evolution.entity.Attendance;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

}
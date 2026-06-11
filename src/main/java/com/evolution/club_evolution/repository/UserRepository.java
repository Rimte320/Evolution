package com.evolution.club_evolution.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evolution.club_evolution.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

}
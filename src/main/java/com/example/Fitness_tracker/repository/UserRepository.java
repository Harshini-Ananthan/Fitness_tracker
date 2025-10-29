package com.example.Fitness_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Fitness_tracker.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
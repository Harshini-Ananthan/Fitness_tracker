package com.example.Fitness_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Fitness_tracker.entity.Workout;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
}
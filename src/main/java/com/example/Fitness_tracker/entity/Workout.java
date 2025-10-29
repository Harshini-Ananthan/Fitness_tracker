package com.example.Fitness_tracker.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
// import java.util.List;

@Entity
@Table(name = "workouts")
@Data
public class Workout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long workout_id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private String workout_name;
    private String description;
    private String difficulty;
    private float duration;
    private LocalDate date;
    private String status;
}
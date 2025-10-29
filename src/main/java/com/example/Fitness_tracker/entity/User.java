package com.example.Fitness_tracker.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
// import java.util.List;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long user_id;

    private String name;
    private String email;
    private String role;
    private int age;
    private float height;
    private float weight;
    private LocalDate join_date;

    // @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    // private List<Ticket> tickets;
}
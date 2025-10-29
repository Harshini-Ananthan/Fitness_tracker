package com.example.Fitness_tracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.Fitness_tracker.entity.Workout;
import com.example.Fitness_tracker.service.WorkoutService;
import com.example.Fitness_tracker.service.UserService;

// import java.time.LocalDate;

@Controller
@RequestMapping("/workouts")
public class WorkoutController {

    @Autowired
    private WorkoutService workoutService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String getAllWorkouts(Model model) {
        model.addAttribute("workouts", workoutService.getAllWorkouts());
        return "workouts/list";
    }

    @GetMapping("/new")
    public String createWorkoutForm(Model model) {
        model.addAttribute("workout", new Workout());
        model.addAttribute("users", userService.getAllUsers());
        return "workouts/form";
    }

    @PostMapping
    public String createWorkout(@ModelAttribute Workout workout) {
        // if (workout.getJoin_date() == null) {
        // workout.setJoin_date(LocalDate.now());
        // }
        workoutService.createWorkout(workout);
        return "redirect:/workouts";
    }

    @GetMapping("/edit/{workout_id}")
    public String editWorkoutForm(@PathVariable Long workout_id, Model model) {
        model.addAttribute("workout", workoutService.getWorkoutById(workout_id).orElseThrow());
        model.addAttribute("users", userService.getAllUsers());
        return "workouts/form";
    }

    @PostMapping("/update/{workout_id}")
    public String updateWorkout(@PathVariable Long workout_id, @ModelAttribute Workout workout) {
        workoutService.updateWorkout(workout_id, workout);
        return "redirect:/workouts";
    }

    @GetMapping("/delete/{workout_id}")
    public String deleteWorkout(@PathVariable Long workout_id) {
        workoutService.deleteWorkout(workout_id);
        return "redirect:/workouts";
    }
}
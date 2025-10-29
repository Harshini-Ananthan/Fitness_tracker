package com.example.Fitness_tracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Fitness_tracker.entity.Workout;
import com.example.Fitness_tracker.repository.WorkoutRepository;

@Service
public class WorkoutService {

    @Autowired
    private WorkoutRepository workoutRepository;

    public List<Workout> getAllWorkouts() {
        return workoutRepository.findAll();
    }

    public Optional<Workout> getWorkoutById(Long workout_id) {
        return workoutRepository.findById(workout_id);
    }

    public Workout createWorkout(Workout workout) {
        return workoutRepository.save(workout);
    }

    public Workout updateWorkout(Long workout_id, Workout workoutDetails) {
        Workout workout = workoutRepository.findById(workout_id).orElseThrow();
        workout.setWorkout_name(workoutDetails.getWorkout_name());
        workout.setDescription(workoutDetails.getDescription());
        workout.setDifficulty(workoutDetails.getDifficulty());
        workout.setDuration(workoutDetails.getDuration());
        workout.setDate(workoutDetails.getDate());
        workout.setStatus(workoutDetails.getStatus());
        return workoutRepository.save(workout);
    }

    public void deleteWorkout(Long workout_id) {
        workoutRepository.deleteById(workout_id);
    }
}
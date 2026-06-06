package com.bodymatch.training.workout;

import java.time.Instant;
import java.util.List;

public record WorkoutSessionResponse(
        Long id,
        Long userId,
        String title,
        Instant startedAt,
        Instant completedAt,
        String status,
        String notes,
        List<ExerciseExecutionResponse> exercises) {

    public static WorkoutSessionResponse from(WorkoutSession session) {
        var exercises = session.getExercises().stream().map(ExerciseExecutionResponse::from).toList();
        return new WorkoutSessionResponse(
                session.getId(),
                session.getUserId().userId(),
                session.getTitle(),
                session.getStartedAt(),
                session.getCompletedAt(),
                session.getStatus().name(),
                session.getNotes(),
                exercises);
    }
}

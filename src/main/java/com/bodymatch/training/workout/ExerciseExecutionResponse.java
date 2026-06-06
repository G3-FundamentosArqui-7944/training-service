package com.bodymatch.training.workout;

import java.math.BigDecimal;

public record ExerciseExecutionResponse(
        Long id,
        String exerciseName,
        int sets,
        int reps,
        BigDecimal loadValue,
        String loadUnit,
        Integer durationSeconds,
        Integer restSeconds,
        String notes) {

    public static ExerciseExecutionResponse from(ExerciseExecution e) {
        return new ExerciseExecutionResponse(
                e.getId(),
                e.getExerciseName(),
                e.getSets(),
                e.getReps(),
                e.getLoad() == null ? null : e.getLoad().value(),
                e.getLoad() == null ? null : e.getLoad().unit(),
                e.getDurationSeconds(),
                e.getRestSeconds(),
                e.getNotes());
    }
}

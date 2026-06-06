package com.bodymatch.training.workout;

import java.math.BigDecimal;

public record AddExerciseExecutionRequest(
        String exerciseName,
        int sets,
        int reps,
        BigDecimal load,
        String loadUnit,
        Integer durationSeconds,
        Integer restSeconds,
        String notes) {
}

package com.bodymatch.training.workout;

import java.time.Instant;

public record StartWorkoutSessionRequest(
        Long userId,
        String title,
        Instant startedAt,
        String notes) {
}

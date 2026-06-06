package com.bodymatch.training.performance;

import java.time.Instant;

public record RegisterProgressMilestoneRequest(
        Long userId,
        String milestone,
        String description,
        Instant achievedAt) {
}

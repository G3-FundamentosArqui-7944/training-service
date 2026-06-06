package com.bodymatch.training.performance;

import java.time.Instant;

public record ProgressRecordResponse(
        Long id,
        Long userId,
        String milestone,
        String description,
        Instant achievedAt) {

    public static ProgressRecordResponse from(ProgressRecord r) {
        return new ProgressRecordResponse(
                r.getId(),
                r.getUserId().userId(),
                r.getMilestone(),
                r.getDescription(),
                r.getAchievedAt());
    }
}

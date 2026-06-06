package com.bodymatch.training.performance;

public record TrainingAnalyticsResponse(
        long totalWorkouts,
        long completedWorkouts,
        long abandonedWorkouts,
        long totalExerciseExecutions,
        long totalVolume,
        double averageVolumePerSession,
        double completionRate) {
}

package com.bodymatch.training.performance;

import java.math.BigDecimal;
import java.time.Instant;

public record PerformanceMetricResponse(
        Long id,
        Long userId,
        String metricType,
        BigDecimal value,
        String unit,
        Instant recordedAt) {

    public static PerformanceMetricResponse from(PerformanceMetric m) {
        return new PerformanceMetricResponse(
                m.getId(),
                m.getUserId().userId(),
                m.getMetricType().name(),
                m.getValue(),
                m.getUnit(),
                m.getRecordedAt());
    }
}

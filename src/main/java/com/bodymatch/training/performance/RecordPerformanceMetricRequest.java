package com.bodymatch.training.performance;

import java.math.BigDecimal;
import java.time.Instant;

public record RecordPerformanceMetricRequest(
        Long userId,
        String metricType,
        BigDecimal value,
        String unit,
        Instant recordedAt) {
}

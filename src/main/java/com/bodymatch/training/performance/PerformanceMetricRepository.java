package com.bodymatch.training.performance;

import com.bodymatch.training.shared.UserId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PerformanceMetricRepository extends JpaRepository<PerformanceMetric, Long> {
    List<PerformanceMetric> findAllByUserIdOrderByRecordedAtDesc(UserId userId);
    List<PerformanceMetric> findAllByUserIdAndMetricTypeOrderByRecordedAtDesc(UserId userId, MetricType type);
}

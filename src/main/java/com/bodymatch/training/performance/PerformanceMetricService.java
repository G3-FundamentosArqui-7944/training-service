package com.bodymatch.training.performance;

import com.bodymatch.training.client.IamGateway;
import com.bodymatch.training.shared.UserId;
import com.bodymatch.training.workout.WorkoutSession;
import com.bodymatch.training.workout.WorkoutSessionRepository;
import com.bodymatch.training.workout.WorkoutSessionStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
public class PerformanceMetricService {
    private final PerformanceMetricRepository performanceMetricRepository;
    private final ProgressRecordRepository progressRecordRepository;
    private final WorkoutSessionRepository workoutSessionRepository;
    private final IamGateway iamGateway;

    public PerformanceMetricService(PerformanceMetricRepository performanceMetricRepository,
                                    ProgressRecordRepository progressRecordRepository,
                                    WorkoutSessionRepository workoutSessionRepository,
                                    IamGateway iamGateway) {
        this.performanceMetricRepository = performanceMetricRepository;
        this.progressRecordRepository = progressRecordRepository;
        this.workoutSessionRepository = workoutSessionRepository;
        this.iamGateway = iamGateway;
    }

    public List<PerformanceMetric> findMetricsByUser(UserId userId, MetricType type) {
        return type != null
                ? performanceMetricRepository.findAllByUserIdAndMetricTypeOrderByRecordedAtDesc(userId, type)
                : performanceMetricRepository.findAllByUserIdOrderByRecordedAtDesc(userId);
    }

    public List<ProgressRecord> findProgressByUser(UserId userId) {
        return progressRecordRepository.findAllByUserIdOrderByAchievedAtDesc(userId);
    }

    @Transactional
    public Optional<PerformanceMetric> recordMetric(RecordPerformanceMetricRequest request) {
        var userId = new UserId(request.userId());
        if (!iamGateway.existsUser(userId)) {
            throw new IllegalArgumentException("User does not exist: " + request.userId());
        }
        var metric = new PerformanceMetric(userId, MetricType.valueOf(request.metricType()),
                request.value(), request.unit(), request.recordedAt());
        performanceMetricRepository.save(metric);
        return Optional.of(metric);
    }

    @Transactional
    public Optional<ProgressRecord> registerMilestone(RegisterProgressMilestoneRequest request) {
        var userId = new UserId(request.userId());
        if (!iamGateway.existsUser(userId)) {
            throw new IllegalArgumentException("User does not exist: " + request.userId());
        }
        var record = new ProgressRecord(userId, request.milestone(),
                request.description(), request.achievedAt());
        progressRecordRepository.save(record);
        return Optional.of(record);
    }

    public TrainingAnalyticsResponse analyticsFor(UserId userId, Instant from, Instant to) {
        var rangeFrom = from != null ? from : Instant.now().minus(90, ChronoUnit.DAYS);
        var rangeTo = to != null ? to : Instant.now();
        var sessions = workoutSessionRepository.findAllByUserIdAndStartedAtBetween(userId, rangeFrom, rangeTo);
        long total = sessions.size();
        long completed = sessions.stream().filter(s -> s.getStatus() == WorkoutSessionStatus.COMPLETED).count();
        long abandoned = sessions.stream().filter(s -> s.getStatus() == WorkoutSessionStatus.ABANDONED).count();
        long executions = sessions.stream().mapToLong(s -> s.getExercises().size()).sum();
        long totalVolume = sessions.stream().mapToLong(WorkoutSession::totalVolume).sum();
        double avgVolume = total == 0 ? 0d : (double) totalVolume / total;
        double completionRate = total == 0 ? 0d : (double) completed / total;
        return new TrainingAnalyticsResponse(total, completed, abandoned, executions, totalVolume, avgVolume, completionRate);
    }
}

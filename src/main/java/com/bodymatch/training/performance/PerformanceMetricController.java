package com.bodymatch.training.performance;

import com.bodymatch.training.shared.UserId;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/training-metrics", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Training Metrics", description = "Performance metrics, progress records and analytics")
public class PerformanceMetricController {
    private final PerformanceMetricService performanceMetricService;

    public PerformanceMetricController(PerformanceMetricService performanceMetricService) {
        this.performanceMetricService = performanceMetricService;
    }

    @PostMapping("/metrics")
    public ResponseEntity<PerformanceMetricResponse> recordMetric(@RequestBody RecordPerformanceMetricRequest request) {
        return performanceMetricService.recordMetric(request)
                .map(PerformanceMetricResponse::from)
                .map(r -> new ResponseEntity<>(r, HttpStatus.CREATED))
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @GetMapping("/metrics/user/{userId}")
    public ResponseEntity<List<PerformanceMetricResponse>> metricsByUser(
            @PathVariable Long userId,
            @RequestParam(required = false) String type) {
        MetricType metricType = type == null ? null : MetricType.valueOf(type);
        var resources = performanceMetricService.findMetricsByUser(new UserId(userId), metricType)
                .stream().map(PerformanceMetricResponse::from).toList();
        return ResponseEntity.ok(resources);
    }

    @PostMapping("/progress")
    public ResponseEntity<ProgressRecordResponse> registerProgress(@RequestBody RegisterProgressMilestoneRequest request) {
        return performanceMetricService.registerMilestone(request)
                .map(ProgressRecordResponse::from)
                .map(r -> new ResponseEntity<>(r, HttpStatus.CREATED))
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @GetMapping("/progress/user/{userId}")
    public ResponseEntity<List<ProgressRecordResponse>> progressByUser(@PathVariable Long userId) {
        var resources = performanceMetricService.findProgressByUser(new UserId(userId))
                .stream().map(ProgressRecordResponse::from).toList();
        return ResponseEntity.ok(resources);
    }

    @GetMapping("/analytics/user/{userId}")
    public ResponseEntity<TrainingAnalyticsResponse> analytics(
            @PathVariable Long userId,
            @RequestParam(required = false) Instant from,
            @RequestParam(required = false) Instant to) {
        return ResponseEntity.ok(performanceMetricService.analyticsFor(new UserId(userId), from, to));
    }
}

package com.bodymatch.training.workout;

import com.bodymatch.training.shared.UserId;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/workout-sessions", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Workout Sessions", description = "Workout session tracking endpoints")
public class WorkoutSessionController {
    private final WorkoutSessionService workoutSessionService;

    public WorkoutSessionController(WorkoutSessionService workoutSessionService) {
        this.workoutSessionService = workoutSessionService;
    }

    @PostMapping
    public ResponseEntity<WorkoutSessionResponse> start(@RequestBody StartWorkoutSessionRequest request) {
        return workoutSessionService.start(request)
                .map(WorkoutSessionResponse::from)
                .map(r -> new ResponseEntity<>(r, HttpStatus.CREATED))
                .orElseGet(() -> ResponseEntity.badRequest().build());
    }

    @PostMapping("/{sessionId}/exercises")
    public ResponseEntity<WorkoutSessionResponse> addExercise(
            @PathVariable Long sessionId, @RequestBody AddExerciseExecutionRequest request) {
        return workoutSessionService.addExercise(sessionId, request)
                .map(WorkoutSessionResponse::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{sessionId}/complete")
    public ResponseEntity<WorkoutSessionResponse> complete(@PathVariable Long sessionId) {
        return workoutSessionService.complete(sessionId)
                .map(WorkoutSessionResponse::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<WorkoutSessionResponse> getById(@PathVariable Long sessionId) {
        return workoutSessionService.findById(sessionId)
                .map(WorkoutSessionResponse::from)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WorkoutSessionResponse>> getByUser(@PathVariable Long userId) {
        var sessions = workoutSessionService.findByUser(new UserId(userId))
                .stream().map(WorkoutSessionResponse::from).toList();
        return ResponseEntity.ok(sessions);
    }
}

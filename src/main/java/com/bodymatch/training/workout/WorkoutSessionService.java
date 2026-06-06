package com.bodymatch.training.workout;

import com.bodymatch.training.client.IamGateway;
import com.bodymatch.training.shared.UserId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class WorkoutSessionService {
    private final WorkoutSessionRepository workoutSessionRepository;
    private final IamGateway iamGateway;

    public WorkoutSessionService(WorkoutSessionRepository workoutSessionRepository, IamGateway iamGateway) {
        this.workoutSessionRepository = workoutSessionRepository;
        this.iamGateway = iamGateway;
    }

    public Optional<WorkoutSession> findById(Long id) {
        return workoutSessionRepository.findById(id);
    }

    public List<WorkoutSession> findByUser(UserId userId) {
        return workoutSessionRepository.findAllByUserIdOrderByStartedAtDesc(userId);
    }

    @Transactional
    public Optional<WorkoutSession> start(StartWorkoutSessionRequest request) {
        var userId = new UserId(request.userId());
        if (!iamGateway.existsUser(userId)) {
            throw new IllegalArgumentException("User does not exist: " + request.userId());
        }
        var startedAt = request.startedAt() != null ? request.startedAt() : Instant.now();
        var session = new WorkoutSession(userId, request.title(), startedAt, request.notes());
        workoutSessionRepository.save(session);
        return Optional.of(session);
    }

    @Transactional
    public Optional<WorkoutSession> addExercise(Long sessionId, AddExerciseExecutionRequest request) {
        var session = workoutSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Workout session not found"));
        var exercise = new ExerciseExecution(
                request.exerciseName(),
                request.sets(),
                request.reps(),
                new Weight(request.load(), request.loadUnit()),
                request.durationSeconds(),
                request.restSeconds(),
                request.notes());
        session.addExercise(exercise);
        workoutSessionRepository.save(session);
        return Optional.of(session);
    }

    @Transactional
    public Optional<WorkoutSession> complete(Long sessionId) {
        var session = workoutSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Workout session not found"));
        session.complete();
        workoutSessionRepository.save(session);
        return Optional.of(session);
    }
}

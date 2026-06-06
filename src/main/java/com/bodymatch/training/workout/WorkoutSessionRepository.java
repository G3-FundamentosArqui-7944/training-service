package com.bodymatch.training.workout;

import com.bodymatch.training.shared.UserId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {
    List<WorkoutSession> findAllByUserIdOrderByStartedAtDesc(UserId userId);
    List<WorkoutSession> findAllByUserIdAndStartedAtBetween(UserId userId, Instant from, Instant to);
}

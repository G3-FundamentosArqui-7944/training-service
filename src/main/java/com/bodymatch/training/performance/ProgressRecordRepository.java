package com.bodymatch.training.performance;

import com.bodymatch.training.shared.UserId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgressRecordRepository extends JpaRepository<ProgressRecord, Long> {
    List<ProgressRecord> findAllByUserIdOrderByAchievedAtDesc(UserId userId);
}

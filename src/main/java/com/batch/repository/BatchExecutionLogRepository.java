package com.batch.repository;

import com.batch.entity.BatchExecutionLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BatchExecutionLogRepository extends JpaRepository<BatchExecutionLog, Long> {
    Optional<BatchExecutionLog> findTopByOrderByExecutedAtDesc();
}


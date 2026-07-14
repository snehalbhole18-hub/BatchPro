package com.batch.job;

import com.batch.entity.BatchExecutionLog;
import com.batch.repository.BatchExecutionLogRepository;
import com.batch.service.DbLockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class NightlyBatchJob {

    @Autowired
    private DbLockService lockService;

    @Autowired
    private BatchExecutionLogRepository logRepo;

    private final String instanceId = UUID.randomUUID().toString();

    @Scheduled(cron = "0 0 2 * * *") // every day at 2 AM
    public void runBatch() {
        if (lockService.acquireLock("nightly_batch")) {
            try {
                System.out.println("Batch executed by instance: " + instanceId);

                BatchExecutionLog log = new BatchExecutionLog();
                //log.setInstanceId(instanceId);
               // log.setExecutedAt(LocalDateTime.now());
                //logRepo.save(log);

                // Business logic goes here
            } finally {
                lockService.releaseLock("nightly_batch");
            }
        } else {
            System.out.println("Instance " + instanceId + " skipped execution.");
        }
    }
}

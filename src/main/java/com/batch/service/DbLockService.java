package com.batch.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DbLockService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public boolean acquireLock(String lockName) {
        try {
            jdbcTemplate.update("INSERT INTO distributed_lock (lock_name, locked_at) VALUES (?, CURRENT_TIMESTAMP)", lockName);
            return true;
        } catch (DataIntegrityViolationException e) {
            return false; // another instance holds the lock
        }
    }

    public void releaseLock(String lockName) {
        jdbcTemplate.update("DELETE FROM distributed_lock WHERE lock_name = ?", lockName);
    }
}

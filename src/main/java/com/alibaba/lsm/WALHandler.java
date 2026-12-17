package com.alibaba.lsm;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class WALHandler {
    private final Lock lock = new ReentrantLock();
    private final LogEntry currentLogEntry;
    private final StringBuilder currentLogContent = new StringBuilder();

    public WALHandler() {
        this.currentLogEntry = new LogEntry();
    }

    public void append(LogEntry logEntry) {
        try {
            lock.lock();
            currentLogEntry = logEntry;
            currentLogContent.append(logEntry.getKey()).append(" ").append(logEntry.getValue()).append("\n");
            // Simulate writing to log file
            // This should be replaced with actual file writing
            System.out.println("WAL: " + currentLogContent.toString());
        } finally {
            lock.unlock();
        }
    }
}
package com.alibaba.lsm;

import org.junit.jupiter.api.Test;

public class WALHandlerTest {
    @Test
    public void testAppendLogEntry() {
        WALHandler handler = new WALHandler();
        LogEntry entry = new LogEntry("key1", "value1");
        handler.append(entry);
    }
}
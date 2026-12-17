package com.alibaba.lsm;

import org.junit.jupiter.api.Test;

public class IntegrationTest {
    @Test
    public void testFullIntegration() {
        LSMKeyValEngine engine = new LSMKeyValEngine();
        engine.put("key1", "value1");
        engine.put("key2", "value2");
        engine.start();
    }
}
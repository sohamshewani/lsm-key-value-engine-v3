package com.alibaba.lsm;

import org.junit.jupiter.api.Test;

public class BloomFilterManagerTest {
    @Test
    public void testUpdate() {
        BloomFilterManager manager = new BloomFilterManager();
        manager.update("key1");
    }
}
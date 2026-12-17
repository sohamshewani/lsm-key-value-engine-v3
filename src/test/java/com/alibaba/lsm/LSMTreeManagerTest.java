package com.alibaba.lsm;

import org.junit.jupiter.api.Test;

public class LSMTreeManagerTest {
    @Test
    public void testPut() {
        LSMTreeManager manager = new LSMTreeManager();
        manager.put("key1", "value1");
    }
}
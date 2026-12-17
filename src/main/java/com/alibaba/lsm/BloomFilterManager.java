package com.alibaba.lsm;

import java.util.HashSet;
import java.util.Set;

public class BloomFilterManager {
    private final Set<String> bloomFilter = new HashSet<>();

    public void update(String key) {
        bloomFilter.add(key);
    }

    public boolean check(String key) {
        return bloomFilter.contains(key);
    }
}
package com.alibaba.lsm;

import java.util.concurrent.ConcurrentHashMap;

public class LSMKeyValEngine {
    private final ConcurrentHashMap<String, String> inMemoryCache = new ConcurrentHashMap<>();
    private final LSMTreeManager lsmTreeManager = new LSMTreeManager();

    public String get(String key) {
        if (inMemoryCache.containsKey(key)) {
            return inMemoryCache.get(key);
        }
        return lsmTreeManager.get(key);
    }

    public void put(String key, String value) {
        inMemoryCache.put(key, value);
        lsmTreeManager.put(key, value);
    }

    public void close() {
        lsmTreeManager.close();
    }
}
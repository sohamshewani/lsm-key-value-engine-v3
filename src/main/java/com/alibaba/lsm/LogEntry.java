package com.alibaba.lsm;

public class LogEntry {
    private String key;
    private String value;

    public LogEntry() {
        this.key = null;
        this.value = null;
    }

    public LogEntry(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
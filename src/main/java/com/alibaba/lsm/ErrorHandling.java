package com.alibaba.lsm;

public class ErrorHandling {
    public static void handleException(Exception e) {
        // Implement custom error handling logic here
        System.err.println("Error occurred: " + e.getMessage());
    }
}
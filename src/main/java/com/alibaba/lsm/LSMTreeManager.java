package com.alibaba.lsm;

import java.util.LinkedList;
import java.util.List;

public class LSMTreeManager {
    private final List<LeafNode> leafNodes = new LinkedList<>();

    public void put(String key, String value) {
        // Simulate putting a value into the LSM tree
        // This should be replaced with actual tree operations
        LeafNode leafNode = new LeafNode(key, value);
        leafNodes.add(leafNode);
    }

    public void mergePendingLogs() {
        // Simulate merging pending logs into the LSM tree
        // This should be replaced with actual tree merging logic
        for (LeafNode node : leafNodes) {
            System.out.println("Merging log: " + node.getKey() + " = " + node.getValue());
        }
        leafNodes.clear();
    }
}
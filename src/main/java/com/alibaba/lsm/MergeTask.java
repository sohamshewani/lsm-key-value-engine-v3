package com.alibaba.lsm;

public class MergeTask implements Runnable {
    private final LeafNode fromNode;
    private final LeafNode toNode;

    public MergeTask(LeafNode fromNode, LeafNode toNode) {
        this.fromNode = fromNode;
        this.toNode = toNode;
    }

    @Override
    public void run() {
        // Implement merging logic here
    }
}
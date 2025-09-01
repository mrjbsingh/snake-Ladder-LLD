package com.snakeladder.model;

public abstract class Obstacle {
    protected final int start;
    protected final int end;
    
    public Obstacle(int start, int end) {
        this.start = start;
        this.end = end;
    }
    
    public abstract int rewardMove();
    
    public int getStart() { return start; }
    public int getEnd() { return end; }
}

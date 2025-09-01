package com.snakeladder.model;

public class Snake extends Obstacle {
    
    public Snake(int start, int end) {
        super(start, end);
        if (start <= end) {
            throw new IllegalArgumentException("Snake start position must be greater than end position");
        }
    }
    
    @Override
    public int rewardMove() {
        return end; // Snake takes player down
    }
    
    @Override
    public String toString() {
        return String.format("Snake{start=%d, end=%d}", start, end);
    }
}

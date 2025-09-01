package com.snakeladder.model;

public class Ladder extends Obstacle {
    
    public Ladder(int start, int end) {
        super(start, end);
        if (start >= end) {
            throw new IllegalArgumentException("Ladder start position must be less than end position");
        }
    }
    
    @Override
    public int rewardMove() {
        return end; // Ladder takes player up
    }
    
    @Override
    public String toString() {
        return String.format("Ladder{start=%d, end=%d}", start, end);
    }
}

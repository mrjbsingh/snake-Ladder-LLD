package com.snakeladder.enums;

public enum DifficultyLevel {
    EASY(3, 2),    // 3 snakes, 2 ladders
    MEDIUM(5, 4),  // 5 snakes, 4 ladders
    HARD(8, 6);    // 8 snakes, 6 ladders
    
    private final int snakeCount;
    private final int ladderCount;
    
    DifficultyLevel(int snakeCount, int ladderCount) {
        this.snakeCount = snakeCount;
        this.ladderCount = ladderCount;
    }
    
    public int getSnakeCount() { return snakeCount; }
    public int getLadderCount() { return ladderCount; }
}

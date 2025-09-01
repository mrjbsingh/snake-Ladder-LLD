package com.snakeladder.model;

import java.util.Random;

public class Dice {
    private final int size;
    private final Random random;
    
    public Dice() {
        this.size = 6; // Standard dice
        this.random = new Random();
    }
    
    public Dice(int size) {
        this.size = size;
        this.random = new Random();
    }
    
    public int rollDice() {
        return random.nextInt(size) + 1;
    }
    
    public int getSize() {
        return size;
    }
}

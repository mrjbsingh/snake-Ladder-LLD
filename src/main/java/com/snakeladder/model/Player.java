package com.snakeladder.model;

import com.snakeladder.enums.PlayerType;
import java.util.UUID;

public class Player {
    private final String playerId;
    private final String name;
    private final PlayerType playerType;
    private int currentPosition;
    private final String userId;
    
    public Player(String name, PlayerType playerType, String userId) {
        this.playerId = UUID.randomUUID().toString();
        this.name = name;
        this.playerType = playerType;
        this.currentPosition = 0; // Starting position
        this.userId = userId;
    }
    
    public void move(int steps) {
        this.currentPosition += steps;
    }
    
    public void setPosition(int position) {
        this.currentPosition = position;
    }
    
    // Getters
    public String getPlayerId() { return playerId; }
    public String getName() { return name; }
    public PlayerType getPlayerType() { return playerType; }
    public int getCurrentPosition() { return currentPosition; }
    public String getUserId() { return userId; }
    
    @Override
    public String toString() {
        return String.format("Player{id='%s', name='%s', type=%s, position=%d}", 
                           playerId, name, playerType, currentPosition);
    }
}

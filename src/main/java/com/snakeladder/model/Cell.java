package com.snakeladder.model;

import java.util.ArrayList;
import java.util.List;

public class Cell {
    private final int position;
    private Obstacle obstacle;
    private final List<Player> players;
    
    public Cell(int position) {
        this.position = position;
        this.players = new ArrayList<>();
        this.obstacle = null;
    }
    
    public void addPlayer(Player player) {
        players.add(player);
    }
    
    public void removePlayer(Player player) {
        players.remove(player);
    }
    
    public void setObstacle(Obstacle obstacle) {
        this.obstacle = obstacle;
    }
    
    public boolean hasObstacle() {
        return obstacle != null;
    }
    
    public int getPosition() { return position; }
    public Obstacle getObstacle() { return obstacle; }
    public List<Player> getPlayers() { return new ArrayList<>(players); }
    
    @Override
    public String toString() {
        return String.format("Cell{position=%d, obstacle=%s, players=%d}", 
                           position, obstacle, players.size());
    }
}

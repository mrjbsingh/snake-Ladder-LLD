package com.snakeladder.model;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Board {
    private final String boardId;
    private final int size;
    private final Map<Integer, Cell> cells;
    private final Map<Integer, Obstacle> obstacles;
    
    public Board(int size) {
        this.boardId = UUID.randomUUID().toString();
        this.size = size;
        this.cells = new HashMap<>();
        this.obstacles = new HashMap<>();
        initializeBoard();
    }
    
    private void initializeBoard() {
        for (int i = 1; i <= size; i++) {
            cells.put(i, new Cell(i));
        }
    }
    
    public void addObstacle(Obstacle obstacle) {
        obstacles.put(obstacle.getStart(), obstacle);
        cells.get(obstacle.getStart()).setObstacle(obstacle);
    }
    
    public Cell getCell(int position) {
        return cells.get(position);
    }
    
    public Obstacle getObstacle(int position) {
        return obstacles.get(position);
    }
    
    public boolean hasObstacle(int position) {
        return obstacles.containsKey(position);
    }
    
    public boolean isValidPosition(int position) {
        return position >= 1 && position <= size;
    }
    
    public String getBoardId() { return boardId; }
    public int getSize() { return size; }
    public Map<Integer, Obstacle> getObstacles() { return new HashMap<>(obstacles); }
    
    @Override
    public String toString() {
        return String.format("Board{id='%s', size=%d, obstacles=%d}", 
                           boardId, size, obstacles.size());
    }
}

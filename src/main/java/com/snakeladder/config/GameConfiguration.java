package com.snakeladder.config;

import com.snakeladder.enums.DifficultyLevel;
import com.snakeladder.model.Board;
import com.snakeladder.model.Snake;
import com.snakeladder.model.Ladder;
import java.util.Random;

public class GameConfiguration {
    private static final Random random = new Random();
    
    public static void setupBoard(Board board, DifficultyLevel difficulty) {
        int boardSize = board.getSize();
        
        // Add snakes
        for (int i = 0; i < difficulty.getSnakeCount(); i++) {
            addRandomSnake(board, boardSize);
        }
        
        // Add ladders
        for (int i = 0; i < difficulty.getLadderCount(); i++) {
            addRandomLadder(board, boardSize);
        }
    }
    
    private static void addRandomSnake(Board board, int boardSize) {
        int maxAttempts = 100;
        int attempts = 0;
        
        while (attempts < maxAttempts) {
            int start = random.nextInt(boardSize - 10) + 11; // Start from position 11 onwards
            int end = random.nextInt(start - 1) + 1; // End before start
            
            if (!board.hasObstacle(start) && !board.hasObstacle(end)) {
                board.addObstacle(new Snake(start, end));
                break;
            }
            attempts++;
        }
    }
    
    private static void addRandomLadder(Board board, int boardSize) {
        int maxAttempts = 100;
        int attempts = 0;
        
        while (attempts < maxAttempts) {
            int start = random.nextInt(boardSize - 10) + 1; // Start from position 1 to boardSize-10
            int end = random.nextInt(boardSize - start) + start + 1; // End after start
            
            if (end <= boardSize && !board.hasObstacle(start) && !board.hasObstacle(end)) {
                board.addObstacle(new Ladder(start, end));
                break;
            }
            attempts++;
        }
    }
    
    public static Board createConfiguredBoard(int size, DifficultyLevel difficulty) {
        Board board = new Board(size);
        setupBoard(board, difficulty);
        return board;
    }
}

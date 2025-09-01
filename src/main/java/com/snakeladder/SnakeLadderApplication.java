package com.snakeladder;

import com.snakeladder.config.GameConfiguration;
import com.snakeladder.enums.*;
import com.snakeladder.model.*;
import com.snakeladder.service.GameRunner;

public class SnakeLadderApplication {
    
    public static void main(String[] args) {
        System.out.println("🎲 Welcome to Snake and Ladder Game! 🎲");
        
        // Create a demo game
        playDemoGame();
    }
    
    private static void playDemoGame() {
        // Create board with MEDIUM difficulty
        Board board = GameConfiguration.createConfiguredBoard(100, DifficultyLevel.MEDIUM);
        
        // Create dice
        Dice dice = new Dice();
        
        // Create game
        Game game = new Game(board, dice);
        
        // Add players
        Player player1 = new Player("Alice", PlayerType.HUMAN, "user1");
        Player player2 = new Player("Bob", PlayerType.COMPUTER, "user2");
        
        game.addPlayer(player1);
        game.addPlayer(player2);
        
        // Display game setup
        System.out.println("\n📋 Game Setup:");
        System.out.printf("Board Size: %d%n", board.getSize());
        System.out.printf("Difficulty: %s%n", DifficultyLevel.MEDIUM);
        System.out.printf("Obstacles: %d%n", board.getObstacles().size());
        
        // Display obstacles
        System.out.println("\n🎯 Obstacles on the board:");
        board.getObstacles().forEach((position, obstacle) -> {
            if (obstacle instanceof Snake) {
                System.out.printf("🐍 Snake: %d → %d%n", obstacle.getStart(), obstacle.getEnd());
            } else {
                System.out.printf("🪜 Ladder: %d → %d%n", obstacle.getStart(), obstacle.getEnd());
            }
        });
        
        System.out.println("\n🎮 Starting game...\n");
        
        // Create game runner and play
        GameRunner gameRunner = new GameRunner(game);
        gameRunner.playGame();
        
        // Display final results
        System.out.println("\n📊 Game Statistics:");
        System.out.printf("Game Duration: %s to %s%n", 
                         game.getStartTime().toString(), 
                         game.getEndTime().toString());
        System.out.printf("Total Players: %d%n", game.getPlayers().size());
        System.out.printf("Winner: %s%n", game.getWinner().getName());
    }
}

package com.snakeladder.service;

import com.snakeladder.model.*;
import com.snakeladder.enums.PlayerType;
import java.util.Random;

public class GameRunner {
    private final Game game;
    private final Random random;
    
    public GameRunner(Game game) {
        this.game = game;
        this.random = new Random();
    }
    
    public void playTurn() {
        if (game.isGameFinished()) {
            return;
        }
        
        Player currentPlayer = game.getCurrentPlayer();
        int diceValue = game.getDice().rollDice();
        
        System.out.printf("%s rolled %d%n", currentPlayer.getName(), diceValue);
        
        movePlayer(currentPlayer, diceValue);
        
        if (checkWinCondition(currentPlayer)) {
            game.finishGame(currentPlayer);
            System.out.printf("🎉 %s wins the game!%n", currentPlayer.getName());
        } else {
            game.nextPlayer();
        }
    }
    
    private void movePlayer(Player player, int steps) {
        int currentPosition = player.getCurrentPosition();
        int newPosition = currentPosition + steps;
        
        // Check if move is valid (doesn't exceed board size)
        if (newPosition > game.getBoard().getSize()) {
            System.out.printf("%s cannot move - would exceed board size%n", player.getName());
            return;
        }
        
        // Remove player from current cell
        if (currentPosition > 0) {
            game.getBoard().getCell(currentPosition).removePlayer(player);
        }
        
        // Move player to new position
        player.setPosition(newPosition);
        game.getBoard().getCell(newPosition).addPlayer(player);
        
        System.out.printf("%s moved from %d to %d%n", player.getName(), currentPosition, newPosition);
        
        // Check for obstacles (snakes or ladders)
        if (game.getBoard().hasObstacle(newPosition)) {
            Obstacle obstacle = game.getBoard().getObstacle(newPosition);
            int finalPosition = obstacle.rewardMove();
            
            // Remove from current position and move to final position
            game.getBoard().getCell(newPosition).removePlayer(player);
            player.setPosition(finalPosition);
            game.getBoard().getCell(finalPosition).addPlayer(player);
            
            if (obstacle instanceof Snake) {
                System.out.printf("🐍 %s hit a snake! Moved down to %d%n", player.getName(), finalPosition);
            } else {
                System.out.printf("🪜 %s climbed a ladder! Moved up to %d%n", player.getName(), finalPosition);
            }
        }
    }
    
    private boolean checkWinCondition(Player player) {
        return player.getCurrentPosition() == game.getBoard().getSize();
    }
    
    public void playGame() {
        game.startGame();
        System.out.printf("🎮 Game started with %d players%n", game.getPlayers().size());
        
        while (!game.isGameFinished()) {
            playTurn();
            
            // For computer players, add a small delay
            Player currentPlayer = game.getCurrentPlayer();
            if (currentPlayer.getPlayerType() == PlayerType.COMPUTER) {
                try {
                    Thread.sleep(1000); // 1 second delay
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        
        System.out.printf("🏁 Game finished! Winner: %s%n", game.getWinner().getName());
    }
    
    public Game getGame() {
        return game;
    }
}

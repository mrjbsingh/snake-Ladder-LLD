package com.snakeladder.model;

import com.snakeladder.enums.GameState;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Game {
    private final String gameId;
    private final Board board;
    private final Dice dice;
    private final List<Player> players;
    private int currentPlayerIndex;
    private GameState gameState;
    private Player winner;
    private final LocalDateTime startTime;
    private LocalDateTime endTime;
    
    public Game(Board board, Dice dice) {
        this.gameId = UUID.randomUUID().toString();
        this.board = board;
        this.dice = dice;
        this.players = new ArrayList<>();
        this.currentPlayerIndex = 0;
        this.gameState = GameState.WAITING;
        this.startTime = LocalDateTime.now();
    }
    
    public void addPlayer(Player player) {
        if (gameState != GameState.WAITING) {
            throw new IllegalStateException("Cannot add players to a game in progress");
        }
        players.add(player);
    }
    
    public void startGame() {
        if (players.size() < 2) {
            throw new IllegalStateException("Need at least 2 players to start the game");
        }
        gameState = GameState.IN_PROGRESS;
    }
    
    public Player   getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }
    
    public void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }
    
    public void finishGame(Player winner) {
        this.winner = winner;
        this.gameState = GameState.FINISHED;
        this.endTime = LocalDateTime.now();
    }
    
    public boolean isGameFinished() {
        return gameState == GameState.FINISHED;
    }
    
    // Getters
    public String getGameId() { return gameId; }
    public Board getBoard() { return board; }
    public Dice getDice() { return dice; }
    public List<Player> getPlayers() { return new ArrayList<>(players); }
    public GameState getGameState() { return gameState; }
    public Player getWinner() { return winner; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    
    @Override
    public String toString() {
        return String.format("Game{id='%s', state=%s, players=%d, winner=%s}", 
                           gameId, gameState, players.size(), 
                           winner != null ? winner.getName() : "none");
    }
}

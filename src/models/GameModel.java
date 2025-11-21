package models;

import game.players.PlayerThread;

import java.util.HashMap;
import java.util.Map;

public class GameModel {
    private final BoardModel board;
    private PlayerThread winner;
    private final int playerCount;
    private final Map<String, PlayerThread> players = new HashMap<>();


    public GameModel(BoardModel board, int playerCount) {
        this.board = board;
        this.playerCount = playerCount;
    }

    public BoardModel getBoard() {
        return board;
    }

    public PlayerThread getWinner() {
        return winner;
    }

    public GameModel setWinner(PlayerThread winner) {
        this.winner = winner;
        return this;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    public Map<String, PlayerThread> getPlayers() {
        return players;
    }


}

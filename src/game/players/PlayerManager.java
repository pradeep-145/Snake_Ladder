package game.players;

import game.Game;
import models.GameModel;


public class PlayerManager {
    private final GameModel model;
    private final Game game;

    public PlayerManager(GameModel model, Game game) {
        this.model = model;
        this.game = game;

    }

    public void createPlayer(int id, String name) {
        PlayerThread player = new PlayerThread(id, name, game);
        model.getPlayers().put(name, player);
        System.out.println("Players created!!");
    }

    public void stopAll() {
        for (PlayerThread e : model.getPlayers().values()) {
            e.stopPlayer();
        }

        model.getPlayers().clear();
    }

    public void start() {
        for (PlayerThread e : model.getPlayers().values()) {
            e.start();
            System.out.println("Players Started!!!");
        }
    }
}

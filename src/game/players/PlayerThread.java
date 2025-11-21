package game.players;


import game.Game;

public class PlayerThread extends Thread {
    private boolean running = true;
    private final int id;
    private final Game game;

    public PlayerThread(int id, String name, Game game) {
        this.id = id;
        setName(name);
        this.game = game;
    }


    void stopPlayer() {
        this.running = false;
        this.interrupt();
    }

    @Override
    public void run() {
        while (running) {
            game.play();
        }
    }
}

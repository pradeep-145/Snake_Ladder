package game;

import game.dice.DiceContext;
import game.dice.NormalDice;
import game.dice.UserDice;
import game.players.PlayerManager;
import game.players.PlayerThread;
import models.GameModel;
import utils.Printer;

public class Game {
    private int turn = 0;
    private final Object lock = new Object();
    private final GameModel model;
    private final Printer printer;
    private PlayerManager manager;

    public Game(GameModel model, Printer printer) {
        this.model = model;
        this.printer = printer;
    }

    public void setManager(PlayerManager manager) {
        this.manager = manager;
    }

    public void play() {
        int playerId = Integer.parseInt(Thread.currentThread().getName().split("P")[1]);
        synchronized (lock) {

            while (playerId != turn) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
//                        e.printStackTrace();
                    return;
                }
            }

            System.out.println("Player " + Thread.currentThread().getName() + " rolling the dice.");
            int value;

            if (model.getWinner() != null) return;
            System.out.println("Enter Dice number between 1 - 6 : ");
            value = playerId == model.getPlayerCount() - 1 ? new DiceContext(new UserDice()).rollDice() : new DiceContext(new NormalDice()).rollDice();


            System.out.println(value);
            updatePosition(playerId, value);
//                Thread.sleep(500);
            turn = turn < model.getPlayerCount() - 1 ? turn + 1 : 0;
            lock.notifyAll();

        }
    }

    private int isLadderStart(int val) {
        try {
            Integer[] ladder = model.getBoard().getLadders().values().stream().filter((a) -> a[0] == val).findFirst().orElse(null);

            return ladder[1];
        } catch (RuntimeException e) {
            return 0;
        }
    }

    private int isSnakeStart(int val) {
        try {


            Integer[] snake = model.getBoard().getSnakes().values().stream().filter((a) -> a[0] == val).findFirst().orElse(null);

            return snake[1];

        } catch (RuntimeException e) {
            return 0;
        }
    }


    private void updatePosition(int player, int value) {
        int updatedPosition = model.getBoard().getPositions().get(player) + value;
        int isLadder = isLadderStart(updatedPosition);
        int isSnake = isSnakeStart(updatedPosition);
        System.out.println("Current Position :" + model.getBoard().getPositions().get(player));
        if (isLadder > 0) {
            model.getBoard().getPositions().set(player, isLadder);
            updatedPosition = isLadder;
            System.out.println("Ladder position : " + model.getBoard().getPositions().get(player));
        } else if (isSnake > 0) {
            model.getBoard().getPositions().set(player, isSnake);
            updatedPosition = isSnake;
            System.out.println("Snake position : " + model.getBoard().getPositions().get(player));
        } else if (updatedPosition < model.getBoard().getSize()) {
            model.getBoard().getPositions().set(player, updatedPosition);

            System.out.println("Updated Position: " + updatedPosition);
        }

        if (updatedPosition == model.getBoard().getSize()) {
            System.out.println("Player P" + player + " won the match.");
            model.setWinner((PlayerThread) Thread.currentThread());
            manager.stopAll();
            return;
        }

        printer.printBoard(model.getBoard());

    }

}

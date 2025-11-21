package game;

import models.BoardModel;
import utils.Printer;

public class Board {
    private final BoardModel model;
    private final Printer printer;

    public Board(BoardModel model, Printer printer) {
        this.model = model;
        this.printer = printer;
    }

    public void createBoard() {


        initBoard();
        initLadders(model.getDifficulty() == 1 ? model.getDimensions() / 2 + 2 : model.getDifficulty() == 2 ? model.getDimensions() / 2 + 1 : model.getDimensions() / 2);
        initSnakes(model.getDifficulty() == 1 ? model.getDimensions() / 2 : model.getDifficulty() == 2 ? model.getDimensions() / 2 + 1 : model.getDimensions() / 2 + 2);
        System.out.println("Board Created Successfully!");

        printer.printBoard(model);

    }

    private void initBoard() {
        for (int i = 0; i < model.getDimensions(); i++) {
            for (int j = 0; j < model.getDimensions(); j++) {
                model.getBoard()[i][j] = '-';
            }
        }

    }

    private void initLadders(int ladderCount) {
        int counter = 0;
        while (counter < ladderCount) {
            int startingPosition = getRandom(2, (model.getSize()) - (model.getDimensions()));
            int endingPosition = getRandom(startingPosition + model.getDimensions(), model.getSize());

            if (ladderStartsAt(startingPosition) || ladderEndsAt(startingPosition))
                continue;
            if (ladderStartsAt(endingPosition) || ladderEndsAt(endingPosition)) continue;

            if (snakeStartsAt(startingPosition) || snakeEndsAt(startingPosition)) continue;
            if (snakeStartsAt(endingPosition) || snakeEndsAt(endingPosition)) continue;
            if (startingPosition == endingPosition) continue;
            model.getLadders().put("L" + counter, new Integer[]{startingPosition, endingPosition});
            counter++;
        }

    }

    private void initSnakes(int snakeCount) {
        int counter = 0;
        while (counter < snakeCount) {
            int head = getRandom(model.getDimensions() + 1, (model.getSize()) - 1);
            int tail = getRandom(1, head - model.getDimensions());

            if (ladderStartsAt(head) || ladderEndsAt(head)) continue;
            if (ladderStartsAt(tail) || ladderEndsAt(tail)) continue;

            if (snakeStartsAt(head) || snakeEndsAt(head)) continue;
            if (snakeStartsAt(tail) || snakeEndsAt(tail)) continue;
            if (head == tail) continue;
            model.getSnakes().put("S" + counter, new Integer[]{head, tail});
            counter++;
        }

    }

    private int getRandom(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }

    private boolean ladderStartsAt(int index) {
        return model.getLadders().values().stream().anyMatch((l) -> l[0] == index);
    }

    private boolean ladderEndsAt(int index) {
        return model.getLadders().values().stream().anyMatch((l) -> l[1] == index);
    }

    private boolean snakeStartsAt(int index) {
        return model.getSnakes().values().stream().anyMatch((l) -> l[0] == index);
    }

    private boolean snakeEndsAt(int index) {
        return model.getSnakes().values().stream().anyMatch((l) -> l[1] == index);
    }
}

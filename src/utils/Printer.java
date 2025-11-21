package utils;

import models.BoardModel;

public class Printer {
    public void printBoard(BoardModel model) {
        char[][] board = model.getBoard();
        final String RESET = "\u001B[0m";
        final String GREEN = "\u001B[32m";       // Snake
        final String RED = "\u001B[38;5;88m";
        int N = board.length;
        int maxCell = N * N;

        System.out.println("\n=========== SNAKE & LADDER BOARD ===========\n");

        for (int row = 0; row < N; row++) {

            for (int col = 0; col < N; col++) {

                int cell;

                // Zig-zag numbering logic
                if (row % 2 == 0) {
                    cell = maxCell - (row * N + col);
                } else {
                    cell = maxCell - (row * N + (N - 1 - col));
                }

                String label = "";
                String color = RESET;

                // Ladder start/end
                for (var e : model.getLadders().entrySet()) {
                    Integer[] val = e.getValue();
                    if (val[0] == cell) {
                        label = "LS" + e.getKey().substring(1);
                        color = GREEN;
                    }
                    if (val[1] == cell) {
                        label = "LE" + e.getKey().substring(1);
                        color = GREEN;
                    }
                }

                // Snake head/tail
                for (var e : model.getSnakes().entrySet()) {
                    Integer[] val = e.getValue();
                    if (val[0] == cell) {
                        label = "SH" + e.getKey().substring(1);
                        color = RED;
                    }
                    if (val[1] == cell) {
                        label = "ST" + e.getKey().substring(1);
                        color = RED;
                    }
                }

                // Player markers
                StringBuilder playersHere = new StringBuilder();
                for (int i = 0; i < model.getPositions().size(); i++) {
                    if (model.getPositions().get(i) == cell) {
                        playersHere.append("P").append(i).append(",");
                    }
                }

                if (!playersHere.isEmpty()) {
                    playersHere = new StringBuilder(playersHere.substring(0, playersHere.length() - 1)); // remove last comma
                }

                String cellText;

                // If players exist in this cell → override ladders/snakes
                if (!playersHere.isEmpty()) {
                    cellText = String.format("%s[%3d %s]%s", "\u001B[93m", cell, playersHere, RESET);
                } else if (!label.isEmpty()) {
                    cellText = String.format("%s[%3d %s]%s", color, cell, label, RESET);
                } else {
                    cellText = String.format("[%3d    ]", cell);
                }

                System.out.print(cellText + " ");
            }
            System.out.println();
        }

        System.out.println("\nLADDERS:");
        model.getLadders().forEach((k, v) -> System.out.println(k + " : [" + v[0] + ", " + v[1] + "]"));

        System.out.println("\nSNAKES:");
        model.getSnakes().forEach((k, v) -> System.out.println(k + " : [" + v[0] + ", " + v[1] + "]"));
    }
}

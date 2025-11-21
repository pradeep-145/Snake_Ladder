package models;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BoardModel {
    private final int dimensions;
    private final int difficulty;
    private final Map<String, Integer[]> ladders= new HashMap<>();
    private final Map<String, Integer[]> snakes = new HashMap<>();
    private final char[][] board;
    private final List<Integer> playerPositions=new ArrayList<>();
    private final int size;


    public BoardModel(int dimensions, int difficulty) {
        this.dimensions = dimensions;
        this.difficulty = difficulty;
        board = new char[dimensions][dimensions];
        this.size = dimensions*dimensions;

    }

    public int getDimensions() {
        return dimensions;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public Map<String, Integer[]> getLadders() {
        return ladders;
    }

    public Map<String, Integer[]> getSnakes() {
        return snakes;
    }

    public char[][] getBoard(){
        return board;
    }

    public int getSize(){
        return this.size;
    }

    public List<Integer> getPositions(){
        return this.playerPositions;
    }
}

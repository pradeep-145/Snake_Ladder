package game.dice;

public class NormalDice implements Dice{
    public int rollDice(){
        return (int) (Math.random()*6)+1;
    }
}

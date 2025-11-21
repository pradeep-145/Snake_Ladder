package game.dice;


public class DiceContext {
    private final Dice dice;

    public DiceContext(Dice d) {
        this.dice = d;
    }

    public int rollDice() {
        return dice.rollDice();
    }
}

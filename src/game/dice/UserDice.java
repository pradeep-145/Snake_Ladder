package game.dice;

import utils.ScannerProvider;

public class UserDice implements Dice{

    public int rollDice(){
        synchronized (ScannerProvider.SCANNER_LOCK) {
            int val;
            do {
                val = ScannerProvider.getScanner().nextInt();

            } while (val < 1 || val > 6);
            return val;
        }
    }
}

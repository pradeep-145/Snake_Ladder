import engine.GameEngine;
import utils.ScannerProvider;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter number of matches : ");
        int matches=ScannerProvider.getScanner().nextInt();
        GameEngine.getInstance()
                .setMatches(matches)
                .initializeGames();
    }
}
package engine;

import game.Board;
import game.Game;
import game.players.PlayerManager;
import models.BoardModel;
import models.GameModel;
import utils.Printer;
import utils.ScannerProvider;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GameEngine {
    private int matches;
    private static final GameEngine engine = new GameEngine();

    private GameEngine(){
    }


    public static GameEngine getInstance() {
        return engine;
    }

    public GameEngine setMatches(int matches) {
        this.matches = matches;
        return this;
    }

    public void initializeGames() {

        ExecutorService executorService = Executors.newCachedThreadPool();
        for (int i = 0; i < matches; i++) {
            
            int finalI = i;
            executorService.submit(() -> {
                System.out.println("Game : " + finalI);

                int dimensions = 10;

                System.out.println("Enter Board options: \n 1 -> Automatic Board (10 x 10)\n 2 -> Custom Board");
                int option = ScannerProvider.getScanner().nextInt();
                if (option == 2) {

                    System.out.println("Enter Dimensions : ");
                    dimensions = ScannerProvider.getScanner().nextInt();
                    while (dimensions < 5) {
                        System.out.println("Invalid dimensions, Please enter number above 5 : ");
                        dimensions = ScannerProvider.getScanner().nextInt();
                    }
                }
                int difficulty = 0;
                while (difficulty <= 0 || difficulty >= 4) {
                    System.out.println("Choose Difficulty: \n 1 -> Easy \n 2 -> Medium \n 3 -> Hard ");

                    difficulty = ScannerProvider.getScanner().nextInt();

                }
                System.out.print("Enter Number of players -> ");

                int playerCount = ScannerProvider.getScanner().nextInt();

                Printer printer = new Printer();
                BoardModel boardModel = new BoardModel(dimensions, difficulty);

                Board board = new Board(boardModel, printer);
                board.createBoard();

                GameModel gameModel = new GameModel(boardModel, playerCount);

                Game game = new Game(gameModel, printer);
                PlayerManager manager = new PlayerManager(gameModel, game);
                for (int j = 0; j < playerCount; j++) {
                    manager.createPlayer(j + 1, "P" + j);
                }
                initPlayers(gameModel);
                game.setManager(manager);

                manager.start();
            });

        }

        executorService.shutdown();
        executorService.close();
    }

    private void initPlayers(GameModel model) {
        for (int i = 0; i < model.getPlayerCount(); i++) {
            model.getBoard().getPositions().add(1);
        }
    }

}

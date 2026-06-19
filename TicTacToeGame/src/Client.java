import Strategy.ColumnWiseWinningStrategy;
import Strategy.DiagnolWiseWinningStrategy;
import Strategy.RowWiseWinningStrategy;
import Strategy.WinningStrategy;
import controller.GameController;
import Module.GameState;
import Module.Player;
import Module.Human;
import Module.Bot;
import Module.Game;
import Module.Symbol;
import Module.BotDifficultyLevel;
import controller.GameController;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Client {
    public static void main(String[] args) {
        GameController gameController=new GameController();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Player Name:");
        String name = sc.nextLine();

        System.out.println("Enter Friendly Name:");
        String friendlyName = sc.nextLine();

        System.out.println("Select Bot Difficulty Level:");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        int difficultyChoice = sc.nextInt();

        BotDifficultyLevel difficultyLevel = switch (difficultyChoice) {
            case 1 -> BotDifficultyLevel.easy;
            case 2 -> BotDifficultyLevel.medium;
            case 3 -> BotDifficultyLevel.hard;
            default -> BotDifficultyLevel.easy;
        };

        List<Player> playerList=new ArrayList<>();
        playerList.add(new Human(1L , name, new Symbol('x'), friendlyName));
        playerList.add(new Bot(2L, "Bot", new Symbol('o'), difficultyLevel));
        int size=3;
        List<WinningStrategy>winningStrategies=new ArrayList<>();
        winningStrategies.add(new RowWiseWinningStrategy());
        winningStrategies.add(new ColumnWiseWinningStrategy());
        winningStrategies.add(new DiagnolWiseWinningStrategy());

        Game game=gameController.startGame(playerList, winningStrategies, size);

        while(gameController.getGameState(game)
                .equals(GameState.IN_Progress)) {

            gameController.displayBoard(game);

            Player currentPlayer =
                    game.getPlayers().get(game.getNextPlayerIndex());

            if(currentPlayer instanceof Human) {

                System.out.println("\n1. Make Move");

                if(!game.getMoves().isEmpty()) {
                    System.out.println("2. Undo");
                }

                int choice = sc.nextInt();

                if(choice == 1) {

                    gameController.makeMove(game);

                } else if(choice == 2 && !game.getMoves().isEmpty()) {

                    gameController.undo(game); // Bot move undo

                    if(!game.getMoves().isEmpty()) {
                        gameController.undo(game); // Human move undo
                    }
                    continue;
                } else {
                    System.out.println("Invalid Choice");
                    continue;
                }
            } else {
                System.out.println("Bot is thinking...");
                gameController.makeMove(game);
            }

            if(gameController.getGameState(game).equals(GameState.Success)) {
                gameController.displayBoard(game);
                System.out.println("Winner is " + gameController.getWinnerFriendlyName(game));
                break;
            }

            if(gameController.getGameState(game).equals(GameState.Draw)) {
                gameController.displayBoard(game);
                System.out.println("Game is ended in draw");
                break;
            }
        }


    }
}
package controller;

import Module.Player;
import Module.GameState;
import Strategy.WinningStrategy;
import  Module.Game;
import Module.Cell;
import Module.CellState;
import Module.Human;

import java.util.List;

public class GameController {
    public  Game startGame(List<Player> players, List<WinningStrategy> winningStrategies, int boardSize){
        Game game=new Game(players, winningStrategies, boardSize);
        return game;
    }

    public GameState getGameState(Game game){
        return game.getGameState();
    }

    public void displayBoard(Game game) {

        List<List<Cell>> cells = game.getBoard().getCells();

        for (int i = 0; i < cells.size(); i++) {

            for (int j = 0; j < cells.get(i).size(); j++) {

                Cell cell = cells.get(i).get(j);

                if (cell.getCellState() == CellState.empty) {
                    System.out.print("|   ");
                } else {
                    System.out.print("| " + cell.getSymbol().getCharacter() + " ");
                }
            }

            System.out.println("|");
        }
    }

    public void undo(Game game) {
        Game.undo();
    }

    public void makeMove(Game game){
        game.makeMove();
    }

    public String getWinner(Game game) {
        if (game.getWinner() == null) {
            return "No Winner";
        }

        return game.getWinner().getName();
    }

    public String getWinnerFriendlyName(Game game) {

        if(game.getWinner() == null){
            return "No Winner";
        }

        if(game.getWinner() instanceof Human){
            return ((Human) game.getWinner()).getFriendlyName();
        }

        return game.getWinner().getName();
    }
}

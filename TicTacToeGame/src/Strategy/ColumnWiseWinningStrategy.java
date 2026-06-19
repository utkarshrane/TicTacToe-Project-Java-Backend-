package Strategy;

import Module.Board;
import Module.Cell;
import Module.Move;

public class ColumnWiseWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWinner(Move move, Board board) {

        int column = move.getCell().getColumn();

        char symbol = move.getPlayer().getSymbol().getCharacter();

        for (int row = 0; row < Board.getSize(); row++) {

            Cell cell = board.getCells().get(row).get(column);

            if (cell.getSymbol() == null || cell.getSymbol().getCharacter() != symbol) {
                return false;
            }
        }

        return true;
    }
}
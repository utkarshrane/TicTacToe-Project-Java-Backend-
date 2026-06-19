package Strategy;

import Module.Board;
import Module.Cell;
import Module.Move;

public class RowWiseWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWinner(Move move, Board board) {

        int row = move.getCell().getRow();
        char symbol = move.getPlayer().getSymbol().getCharacter();

        for (int col = 0; col < Board.getSize(); col++) {

            Cell cell = board.getCells().get(row).get(col);

            if (cell.getSymbol() == null || cell.getSymbol().getCharacter() != symbol) {
                return false;
            }
        }

        return true;
    }
}
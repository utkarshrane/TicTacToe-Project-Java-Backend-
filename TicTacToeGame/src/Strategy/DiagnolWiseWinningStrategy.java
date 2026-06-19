package Strategy;

import Module.Board;
import Module.Cell;
import Module.Move;

public class DiagnolWiseWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWinner(Move move, Board board) {

        int row = move.getCell().getRow();
        int col = move.getCell().getColumn();

        if (row != col) {
            return false;
        }

        char symbol = move.getPlayer().getSymbol().getCharacter();

        for (int i = 0; i < Board.getSize(); i++) {

            Cell cell = board.getCells().get(i).get(i);

            if (cell.getSymbol() == null || cell.getSymbol().getCharacter() != symbol) {
                return false;
            }
        }

        return true;
    }
}

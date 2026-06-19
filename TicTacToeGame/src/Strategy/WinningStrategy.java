package Strategy;
import Module.Move;
import Module.Board;

import java.lang.classfile.Interfaces;

public interface WinningStrategy {
    boolean checkWinner(Move move, Board board);
}

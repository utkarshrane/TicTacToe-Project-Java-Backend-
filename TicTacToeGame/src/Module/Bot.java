package Module;

import java.util.ArrayList;
import java.util.Random;
import java.util.List;

public class Bot extends  Player{
    private BotDifficultyLevel botDifficultyLevel;

    public  Bot(Long id, String name, Symbol symbol, BotDifficultyLevel botDifficultyLevel){
        super(id, name, symbol, PlayerType.Bot);
        this.botDifficultyLevel=botDifficultyLevel;

    }


    public BotDifficultyLevel getBotDifficultyLevel() {
        return botDifficultyLevel;
    }

    public void setBotDifficultyLevel(BotDifficultyLevel botDifficultyLevel) {
        this.botDifficultyLevel = botDifficultyLevel;
    }

    @Override
    public Move makeMove(Board board) {

        System.out.println("Bot Difficulty : " + botDifficultyLevel);

        switch (botDifficultyLevel) {

            case easy:
                return makeEasyMove(board);

            case medium:
                return makeMediumMove(board);

            case hard:
                return makeHardMove(board);

            default:
                return makeEasyMove(board);
        }
    }

    private Move makeEasyMove(Board board) {

        //System.out.println("Bot Made Easy Move");

        for (int i = 0; i < Board.getSize(); i++) {

            for (int j = 0; j < Board.getSize(); j++) {

                Cell cell = board.getCells().get(i).get(j);

                if (cell.getCellState() == CellState.empty) {
                    return new Move(cell, this);
                }
            }
        }

        return null;
    }

    private Move makeMediumMove(Board board) {

        //System.out.println("Bot Made Medium Move");

        List<Cell> emptyCells = new ArrayList<>();

        for (int i = 0; i < Board.getSize(); i++) {

            for (int j = 0; j < Board.getSize(); j++) {

                Cell cell = board.getCells().get(i).get(j);

                if (cell.getCellState() == CellState.empty) {
                    emptyCells.add(cell);
                }
            }
        }

        if (emptyCells.isEmpty()) {
            return null;
        }

        Random random = new Random();

        Cell chosenCell = emptyCells.get(random.nextInt(emptyCells.size()));

        return new Move(chosenCell, this);
    }

    private Move makeHardMove(Board board) {

        //System.out.println("Bot Made Hard Move");

        int center = Board.getSize() / 2;

        Cell centerCell =
                board.getCells().get(center).get(center);

        if (centerCell.getCellState() ==
                CellState.empty) {

            return new Move(centerCell, this);
        }

        return makeMediumMove(board);
    }
}

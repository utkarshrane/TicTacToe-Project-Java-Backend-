package Module;


import Strategy.WinningStrategy;
import Module.Board;

import java.util.ArrayList;
import java.util.List;


public class Game {
    private static Board board;
    private static List<Player> players;

    static Integer nextPlayerIndex;
    private static GameState gameState;

    private static List<Move> moves;
    private List<WinningStrategy> winningStrategies;
    private static Player winner;



    public Game(List<Player> players, List<WinningStrategy> winningStrategies, int boardSize){
        this.players=players;
        this.winningStrategies=winningStrategies;
        this.winner=null;
        this.gameState=GameState.IN_Progress;
        this.moves=new ArrayList<>();
        this.nextPlayerIndex=0;
        this.board=new Board(boardSize);
    }

    private Boolean validateMove(Move move){
        int row=move.getCell().getRow();
        int col=move.getCell().getCol();

        if(row< 0 || col<0 || row>= Board.getSize() || col>= Board.getSize()){
            return  false;
        }

        return board.getCells().get(row).get(col).getCellState().equals(CellState.empty);
    }

    public void makeMove() {

        Player player = players.get(nextPlayerIndex);

        System.out.println(player.getName() + "'s turn");

        Move move = player.makeMove(board);

        if (!validateMove(move)) {
            System.out.println("Invalid Move");
            return;
        }

        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        // Actual board cell
        Cell actualCell = board.getCells().get(row).get(col);

        actualCell.setCellState(CellState.filled);
        actualCell.setSymbol(player.getSymbol());

        // Important: move ko actual board cell se update karo
        move.setCell(actualCell);

        moves.add(move);

        for (WinningStrategy winningStrategy : winningStrategies) {

            boolean isWinner = winningStrategy.checkWinner(move, board);

            if (isWinner) {

                winner = player;
                gameState = GameState.Success;

                System.out.println("Congratulations " + player.getName());

                return;
            }
        }

        // Check Winner
        for (WinningStrategy winningStrategy : winningStrategies) {

            if (winningStrategy.checkWinner(move, board)) {

                winner = player;
                gameState = GameState.Success;

                System.out.println("Congratulations " + player.getName());

                return;
            }
        }

        // Draw Check
        if (moves.size() == Board.getSize() * Board.getSize()) {

            gameState = GameState.Draw;
            return;
        }

        // Next Player
        nextPlayerIndex++;

        if (nextPlayerIndex >= players.size()) {
            nextPlayerIndex = 0;
        }
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public Integer getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(Integer nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public void setMoves(List<Move> moves) {
        this.moves = moves;
    }

    public List<WinningStrategy> getWinningStrategies() {
        return winningStrategies;
    }

    public void setWinningStrategies(List<WinningStrategy> winningStrategies) {
        this.winningStrategies = winningStrategies;
    }

    public static void undo() {

        if(moves.isEmpty()){
            System.out.println("No moves to undo");
            return;
        }

        Move lastMove = moves.remove(moves.size()-1);

        int row = lastMove.getCell().getRow();
        int col = lastMove.getCell().getCol();

        Cell cell = board.getCells().get(row).get(col);

        cell.setCellState(CellState.empty);
        cell.setSymbol(null);

        nextPlayerIndex--;

        if(nextPlayerIndex < 0){
            nextPlayerIndex = players.size()-1;
        }

        winner = null;
        gameState = GameState.IN_Progress;
    }
}

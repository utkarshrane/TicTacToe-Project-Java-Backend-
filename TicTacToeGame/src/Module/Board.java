package Module;

import java.util.ArrayList;
import java.util.List;

public class Board {
    List<List<Cell>> cells;
    private static Integer size;

    public Board(int size){
        Board.size =size;

        cells=new ArrayList<>();
        for(int i=0; i<size; i++){
            cells.add(new ArrayList<>());
            for(int j=0; j<size; j++){
                cells.get(i).add(new Cell(i,j));
            }
        }
    }

    public List<List<Cell>> getCells() {
        return cells;
    }

    public void setCells(List<List<Cell>> cells) {
        this.cells = cells;
    }

    public static Integer getSize() {
        return size;
    }

    public void setSize() {
        size = size;
    }
}

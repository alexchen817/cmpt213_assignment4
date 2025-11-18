package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {
    private List<Cell> cells;
    Random rand = new Random();
    private final int MAX_INT = 15;
    private final int MIN_INT = 0;

    public GameBoard() {
        initializeCells();
    }

    private void initializeCells() {
        cells = new ArrayList<>();
        int size = 9;
        for (int i = 0; i < size; i++) {
            // 0 to 15 inclusive
            int randNum = rand.nextInt(16);
            if (i == 4) {
                // inner cell
                cells.add(new InnerCell(randNum));
            } else {
                cells.add(new OuterCell(randNum));
            }
        }
    }

    public Cell getCell(int idx) {
        return cells.get(idx);
    }

    public int getSize() {
        return this.cells.size();
    }
}

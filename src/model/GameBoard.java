package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {
    private InnerCell innerCell;
    private List<Cell> outerCells;
    Random rand = new Random();
    private final int MAX_INT = 15;
    private final int MIN_INT = 0;

    public GameBoard() {
        initializeCells();
    }

    private void initializeCells() {
        // init inner cell random
        int randNum = rand.nextInt(16);
        innerCell = new InnerCell(randNum);
        // init outer cell
        outerCells = new ArrayList<>();
        int size = 8;
        for (int i = 0; i < size; i++) {
            // 0 to 15 inclusive
            randNum = rand.nextInt(16);
            outerCells.add(new OuterCell(randNum));
        }
    }

    public Cell getOuterCell(int idx) {
        return outerCells.get(idx);
    }

    public int getOuterCellSize() {
        return this.outerCells.size();
    }

    public InnerCell getInnerCell() {
        return this.innerCell;
    }

    public List<Cell> getOuterCellList() {
        return this.outerCells;
    }
}

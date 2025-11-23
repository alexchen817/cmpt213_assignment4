package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {
    private InnerCell innerCell;
    private List<OuterCell> outerCells;
    Random rand = new Random();
    private final int MAX_INT = 15;

    //for lightning wand and sparkle dagger weapons
    private long fillStartTime;
    //for fire staff, frost bow, stone hammer, and diamond sword
    private List<Integer> fillHistory;


    public GameBoard() {
        initializeCells();
        this.fillHistory = new ArrayList<>();
    }

    private void initializeCells() {
        // init inner cell random
        int randNum = rand.nextInt(MAX_INT + 1);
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

    public OuterCell getOuterCell(int idx) {
        return outerCells.get(idx);
    }

    public int getOuterCellsSize() {
        return this.outerCells.size();
    }

    public InnerCell getInnerCell() {
        return this.innerCell;
    }

    public List<OuterCell> getOuterCellList() {
        return this.outerCells;
    }

    public Random getRandomGenerator() {
        return this.rand;
    }

    // methods to support weapon implementation!!!
    public void startFill() {
        this.fillStartTime = System.currentTimeMillis();
        this.fillHistory.clear();
    }

    public void addToFillHistory(int value) {
        this.fillHistory.add(value);
    }

    public List<Integer> getFillHistory() {
        return this.fillHistory;
    }

    public long getFillDuration() {
        return System.currentTimeMillis() - this.fillStartTime;
    }

    public void resetFillStats() {
        this.fillHistory.clear();
        this.fillStartTime = 0;
    }
}

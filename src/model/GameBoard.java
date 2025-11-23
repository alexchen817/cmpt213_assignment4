package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {
    private InnerCell innerCell;
    private List<OuterCell> outerCells;
    Random rand = new Random();
    private final int MAX_INT = 15;
    private final int DAMAGE = 50; 

    //for lightning wand and sparkle dagger weapons
    private long fillStartTime;
    //for fire staff, frost bow, stone hammer, and diamond sword
    private List<Integer> fillHistory;
    
    //needed for all weapons
    private int lastFilledCellIndex;
    private List<Opponent> opponents;

    public GameBoard() {
        initializeCells();
        this.fillHistory = new ArrayList<>();
        this.lastFilledCellIndex = -1;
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

    public int getDAMAGE() {
        return DAMAGE;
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

    public void setLastFilledCellIndex(int idx) {
        this.lastFilledCellIndex = idx;
    }

    public int getPrimaryTargetIndex() {
        if (lastFilledCellIndex == -1) return -1;

        switch (lastFilledCellIndex) {
            case 0: case 3: case 5: return 0;
            case 1: case 6: return 1;
            case 2: case 4: case 7: return 2;
            default: return -1;
        }
    }

    public void resetFillStats() {
        this.fillHistory.clear();
        this.lastFilledCellIndex = -1;
        this.fillStartTime = 0;
    }

    public void setOpponents(List<Opponent> opponents) {
        this.opponents = opponents;
    }

    public List<Opponent> getOpponents() {
        return this.opponents;
    }
}

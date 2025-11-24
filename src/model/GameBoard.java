package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {
    private InnerCell innerCell;
    private List<OuterCell> outerCells;
    Random rand = new Random();
    private int MAX_INT = 15;
    private final int DAMAGE = 50; 
    private final int OPPONENT_HEALTH = 200;
    //for lightning wand and sparkle dagger weapons
    private long fillStartTime;
    //for fire staff, frost bow, stone hammer, and diamond sword
    private List<Integer> fillHistory;



    //needed for all weapons
    private int lastFilledCellIndex;
    private List<Opponent> opponents;

    public GameBoard() {
        initializeCells();
        initializeOpponents();
        this.fillHistory = new ArrayList<>();
        this.lastFilledCellIndex = -1;
    }

    private void initializeOpponents() {
        opponents = new ArrayList<>();
        // init opponents
        for (int i = 0; i < 3; i++) {
            opponents.add(new Opponent(OPPONENT_HEALTH));
        }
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
            randNum = rand.nextInt(MAX_INT + 1);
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

    public int getLastFilledCellIndex() {
        return lastFilledCellIndex;
    }

    public void setLastFilledCellIndex(int idx) {
        this.lastFilledCellIndex = idx;
    }

    public int getCellIdx(OuterCell cell) {
        for (int i = 0; i < getOuterCellsSize(); i++) {
            if (cell == getOuterCell(i)) {
                return i;
            }
        }
        // return -1 if not found
        return -1;
    }

    public void replaceInnerCell(OuterCell cell) {
        InnerCell innerCell = getInnerCell();
        // replace
        innerCell.setValue(cell.getValue());
    }

    public List<OuterCell> getAllMatchingCells(int sum) {
        List<OuterCell> matchingCells = new ArrayList<>();
        InnerCell innerCell = getInnerCell();
        for (int i = 0; i < getOuterCellsSize(); i++) {
            int value = getOuterCell(i).getValue();
            int intermediateSum = value + innerCell.getValue();
            if (intermediateSum == sum) {
                matchingCells.add(getOuterCell(i));
            }
        }
        return matchingCells;
    }

    public OuterCell getNonFilledMatchingCell(List<OuterCell> matchingCells) {
        for (int i = 0; i < matchingCells.size(); i++) {
            OuterCell currentCell = matchingCells.get(i);
            if (!currentCell.isFilled()) {
                return currentCell;
            }
        }

        // if all cells are already filled then return a randomized, nonfilled cell
        return getRandomMatchingCell(matchingCells);
    }

    private OuterCell getRandomMatchingCell(List<OuterCell> matchingCells) {
        Random rand = getRandomGenerator();
        int randNum = rand.nextInt(matchingCells.size());
        return matchingCells.get(randNum);
    }

    public void replaceMatchingCell(OuterCell cell) {
        Random rand = getRandomGenerator();
        int randNum = rand.nextInt(MAX_INT + 1);
        cell.setValue(randNum);
    }

    public int getPrimaryTargetIndex() {
        if (lastFilledCellIndex == -1) return -1;

        return switch (lastFilledCellIndex) {
            case 0, 3, 5 -> 0;
            case 1, 6 -> 1;
            case 2, 4, 7 -> 2;
            default -> -1;
        };
    }

    public void resetFillStats() {
        this.fillHistory.clear();
        this.lastFilledCellIndex = -1;
        this.fillStartTime = 0;
    }

    public List<Opponent> getOpponents() {
        return this.opponents;
    }

    public void resetOpponentHealth() {
        for (Opponent opponent : opponents) {
            opponent.setHealth(OPPONENT_HEALTH);
        }
    }

    public void setOpponentHealth(int newHealth) {
        for (Opponent opponent : opponents) {
            opponent.setHealth(newHealth);
        }
    }
    public void setMaxBoardValue(int value) {
        MAX_INT = value;
    }
}

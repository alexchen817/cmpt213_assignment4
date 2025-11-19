package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoardManager {
    // NOTE: notify observers when events happen
    // methods should contain the player move, opponents moves, attacks, fills, etc

    private GameBoard gameBoard;
    private int strength;
    private List<Opponent> opponents;
    private UserCharacter userCharacter;
    private int lastChangedCellIdx;

    public GameBoardManager() {
        gameBoard = new GameBoard();
        this.strength = 0;
        opponents = new ArrayList<>();
        // init opponents
        for (int i = 0; i < 3; i++) {
            opponents.add(new Opponent());
        }
        userCharacter = new UserCharacter();
        // no cell changed when starting game
        this.lastChangedCellIdx = -1;
    }

    public GameBoard getBoard() {
        return this.gameBoard;
    }

    public int getStrength() {
        return strength;
    }

    public void addStrength(int strength) {
        this.strength += strength;
    }

    public OuterCell getNonFilledMatchingCell(List<OuterCell> matchingCells) {
        for (OuterCell currentCell : matchingCells) {
            if (!currentCell.isFilled()) {
                return currentCell;
            }
        }

        // if all cells are already filled then return a randomized, nonfilled cell
        return getRandomMatchingCell(matchingCells);
    }

    private OuterCell getRandomMatchingCell(List<OuterCell> matchingCells) {
        Random rand = gameBoard.getRandomGenerator();
        int randNum = rand.nextInt(matchingCells.size());
        return matchingCells.get(randNum);
    }

    public void addToFill(OuterCell cell) {
        cell.setFilled();
        strength += cell.getValue();
    }

    public void replaceInnerCell(OuterCell cell) {
        InnerCell innerCell = gameBoard.getInnerCell();
        // replace
        innerCell.setValue(cell.getValue());
    }

    public List<OuterCell> getAllMatchingCells(int sum) {
        List<OuterCell> matchingCells = new ArrayList<>();
        InnerCell innerCell = gameBoard.getInnerCell();
        for (int i = 0; i < gameBoard.getOuterCellsSize(); i++) {
            int value = gameBoard.getOuterCell(i).getValue();
            int intermediateSum = value + innerCell.getValue();
            if (intermediateSum == sum) {
                matchingCells.add(gameBoard.getOuterCell(i));
            }
        }
        return matchingCells;
    }

    public void replaceMatchingCell(OuterCell cell) {
        Random rand = gameBoard.getRandomGenerator();
        int randNum = rand.nextInt(16);
        cell.setValue(randNum);
    }

    public List<Opponent> getOpponents() {
        return this.opponents;
    }

    public UserCharacter getUserCharacter() {
        return this.userCharacter;
    }
    public int getLastChangedCellIndex() {
        return lastChangedCellIdx;
    }

    public int getCellIdx(OuterCell cell) {

    }
}

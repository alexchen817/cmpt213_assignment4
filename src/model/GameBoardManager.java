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
    private int lastFilledCellIndex;

    public GameBoardManager() {
        gameBoard = new GameBoard();
        this.strength = 0;
        opponents = new ArrayList<>();
        // init opponents
        int opponentHealth = 500;
        for (int i = 0; i < 3; i++) {
            opponents.add(new Opponent(opponentHealth));
        }
        int userHealth = 1000;
        userCharacter = new UserCharacter(userHealth);
        // no cell changed when starting game
        this.lastFilledCellIndex = -1;
    }

    public GameBoard getBoard() {
        return this.gameBoard;
    }

    public int getStrength() {
        return strength;
    }

    public OuterCell getNonFilledMatchingCell(List<OuterCell> matchingCells) {
        for (int i = 0; i < matchingCells.size(); i++) {
            OuterCell currentCell = matchingCells.get(i);
            if (!currentCell.isFilled()) {
                lastFilledCellIndex = getCellIdx(currentCell);
                return currentCell;
            }
        }

        // if all cells are already filled then return a randomized, nonfilled cell
        return getRandomMatchingCell(matchingCells);
    }

    private OuterCell getRandomMatchingCell(List<OuterCell> matchingCells) {
        Random rand = gameBoard.getRandomGenerator();
        int randNum = rand.nextInt(matchingCells.size());
        OuterCell randomMatchingCell = matchingCells.get(randNum);
        // update the last changed cell idx
        lastFilledCellIndex = getCellIdx(randomMatchingCell);
        return randomMatchingCell;
    }

    public void addToFill(OuterCell cell) {
        if (gameBoard.getFillHistory().isEmpty()) {
            gameBoard.startFill();
        }
        cell.setFilled();
        strength += cell.getValue();
        gameBoard.addToFillHistory(cell.getValue());
        gameBoard.setLastFilledCellIndex(getCellIdx(cell));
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

    public int getLastFilledCellIndex() {
        return this.lastFilledCellIndex;
    }

    public int getCellIdx(OuterCell cell) {
        for (int i = 0; i < getBoard().getOuterCellsSize(); i++) {
            if (cell == getBoard().getOuterCell(i)) {
                return i;
            }
        }
        // return -1 if not found
        return -1;
    }

    public void clearFill() {
        for (OuterCell cell : getBoard().getOuterCellList()) {
            cell.resetFilled();
        }
        this.strength = 0;
        gameBoard.resetFillStats();
    }

    public void damageOpponent(int idx) {
        // check which index to damage an opponent.
        List<Opponent> opponents = getOpponents();
        switch (idx) {
            case 0, 3, 5 -> decrementHealth(opponents.getFirst());
            case 1, 6 -> decrementHealth(opponents.get(1));
            case 2, 4, 7 -> decrementHealth(opponents.getLast());
        }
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

    private void decrementHealth(Opponent opponent) {
        opponent.decrementHealth(this.strength);
    }
}

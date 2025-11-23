package view;

import model.*;

import java.util.ArrayList;
import java.util.List;

public class TextUI {
    GameBoardManager manager;
    TextUIHelper UIhelper;

    public TextUI() {
        manager = new GameBoardManager();
        UIhelper = new TextUIHelper();
    }

    public void startGame() {
        printWelcome();
        while (true) {
            printBoard();
            processTurn();
            if (allCellsFilled()) {
                System.out.println("Fill complete! Strength is " + manager.getStrength());
                damageOpponent();
                clearBoard();
            }
            // spacing
            System.out.println();
        }
    }

    private void clearBoard() {
        manager.clearFill();
    }

    private void damageOpponent() {
        int idx = manager.getLastChangedCellIndex();
        manager.damageOpponent(idx);
    }

    private boolean allCellsFilled() {
        GameBoard gameBoard = manager.getBoard();
        for (OuterCell outerCell : gameBoard.getOuterCellList()) {
            if (!outerCell.isFilled()) {
                return false;
            }
        }
        return true;
    }

    private void processTurn() {
        String sum = getInput();
        if (sum.equals("gear")) {

        } else if (sum.startsWith("cheat")) {

        } else if (sum.startsWith("rings")) {

        } else if (sum.startsWith("max")) {

        } else if (sum.startsWith("stats")) {

        } else if (sum.startsWith("new")) {

        } else {
            // Attempt to parse as a number
            try {
                int number = Integer.parseInt(sum);
                validateUserSum(number);
            } catch (NumberFormatException e) {
                // Input is invalid
                System.out.println("Invalid input. Please enter a valid command or number.");
            }
        }

    }

    private void validateUserSum(int sum) {
        // get all occurrences of matching cells
        List<OuterCell> matchingCells = manager.getAllMatchingCells(sum);
        if (matchingCells.isEmpty()) {
            // not a successful move
            // opponent attacks player character every 3-5 turns
        } else {
            // successful
            // get a non-filled cell
            OuterCell cell = manager.getNonFilledMatchingCell(matchingCells);
            // add matching cell to fill strength
            manager.addToFill(cell);
            // replace middle cell with number in the matching cell
            manager.replaceInnerCell(cell);
            //  replace matching cell with another random number
            manager.replaceMatchingCell(cell);
        }
    }

    private String getInput() {
        System.out.print("Enter a sum: ");
        return UIhelper.getInput();
    }

    private void printWelcome() {
        System.out.println("------------------------\n" +
                "Welcome to Sum-Awesome Game!\n" +
                "by Alex Chen and Daniel Shi\n" +
                "------------------------");
    }

    private void printBoard() {
        GameBoard board = manager.getBoard();
        InnerCell innerCell = board.getInnerCell();
        List<Cell> allCells = new ArrayList<>(board.getOuterCellList());
        allCells.add(4, innerCell);
        System.out.println("===============================");
        printOpponentsHealth();
        for (int i = 0; i < allCells.size(); i++) {
            Cell currCell = allCells.get(i);
            if (i % 3 == 0) {
                System.out.println();
            }
            if (currCell.isFilled()) {
                String value =  "_" + currCell.getValue() + "_";
                System.out.printf("%-10s", value);
            } else {
                System.out.printf("%-10d", currCell.getValue());
            }
        }
        System.out.println();
        printUserHealth();
        printFillStrength();
        System.out.println();
    }

    private void printFillStrength() {
        System.out.println("Fill Strength: " + manager.getStrength());
    }

    private void printUserHealth() {
        UserCharacter userCharacter = manager.getUserCharacter();
        System.out.println("Player Health: [" + userCharacter.getHealth() + "]");
    }

    private void printOpponentsHealth() {
        List<Opponent> opponents = manager.getOpponents();
        for (Opponent opponent : opponents) {
            String health = "[" + opponent.getHealth() + "]";
            System.out.printf("%-10s", health);
        }
    }
}

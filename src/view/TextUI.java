package view;

import model.Cell;
import model.GameBoard;
import model.GameBoardManager;
import model.InnerCell;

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
        printBoard();
        userTurn();
    }

    private void userTurn() {
        int sum = getSum();
        if (validateSum(sum)) {
            // successful
            // get all occurrences of matching cells
            // check if they are full

            // add matching cell to fill strength
            // replace middle cell with number in the matching cell
            // number in matching cell is replaced with random number in allowed range

        } else {
            // not a successful move
            // opponent attacks player character
        }

        // when user has added all cells around outside the board to fill, attack opponents

        // when all characters on opponents team are defeated player wins random equipment
    }

    private boolean validateSum(int sum) {
        GameBoard board = manager.getBoard();
        Cell innerCell = board.getInnerCell();
        for (int i = 0; i < board.getOuterCellSize(); i++) {
            int intermediateSum = board.getOuterCell(i).getValue() + innerCell.getValue();
            if (intermediateSum == sum) {
                return true;
            }
        }
        return false;
    }

    private int getSum() {
        System.out.print("Enter a sum: ");
        String move = UIhelper.getSum();
        return Integer.parseInt(move);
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
        for (int i = 0; i < allCells.size(); i++) {
            Cell currCell = allCells.get(i);
            if (i % 3 == 0) {
                System.out.println();
            }
            System.out.printf("%-10d", currCell.getValue());
        }
    }
}

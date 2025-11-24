package view;

import model.*;
import model.equipment.rings.Ring;
import model.equipment.weapons.Equipment;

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
                System.out.println("Fill complete!");
                damageOpponent();
                clearBoard();
            }

            if (allOpponentsDead()) {
                // reward player with a random equipment item
                System.out.println("All Opponents Defeated. Rewarding Random Equipment.");
                Equipment reward = manager.getRandomEquipment();
                printEarnedEquipment(reward);
                if (manager.checkRingInventoryFull(reward)) {
                    handleRingReward(reward);
                } else {
                    handleEquipment(reward);
                }
                resetBoard();
            }
            // spacing
            System.out.println();
        }
    }

    private void handleRingReward(Equipment reward) {
        if (manager.checkRingInventoryFull(reward)) {
            UserCharacter userCharacter = manager.getUserCharacter();
            System.out.println("Ring Inventory Full! Please select a ring to replace:");
            for (int i = 0; i < userCharacter.getRingsSize(); i++) {
                System.out.println(i + ". " + userCharacter.getRingsList().get(i));
            }
        }
    }



    private void resetBoard() {
        System.out.println();
        System.out.println("New Game Started");
        System.out.println("================");
        manager.resetPlayerHealth();
        manager.resetOpponentsHealth();
    }

    private void handleEquipment(Equipment reward) {
        System.out.print("Would you like to equip this item? (Y/N): ");
        String input = promptYN();
        if (input.equalsIgnoreCase("y")) {
            System.out.println("Equipped " + reward.getName());
            manager.getUserCharacter().addEquipment(reward);
        } else {
            System.out.println(reward.getName() + " discarded");
        }
    }

    private String promptYN() {
        String input = UIhelper.getInput();
        while (!input.equalsIgnoreCase("y")
                && !input.equalsIgnoreCase("n")) {
            System.out.println("Please Enter Y or N.");
            input = UIhelper.getInput();
        }
        return input;
    }

    private void printEarnedEquipment(Equipment reward) {
        System.out.println("Earned " + reward.getName() + "!");
    }

    private boolean allOpponentsDead() {
        return manager.allOpponentsDead();
    }

    private void clearBoard() {
        manager.clearFill();
    }

    private void damageOpponent() {

        int idx = manager.getBoard().getLastFilledCellIndex();
        manager.defaultFillDamage(idx);
    }

    private boolean allCellsFilled() {
        return manager.allCellsFilled();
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
        GameBoard board = manager.getBoard();
        // get all occurrences of matching cells
        List<OuterCell> matchingCells = board.getAllMatchingCells(sum);
        if (matchingCells.isEmpty()) {
            // not a successful move
            // opponent attacks player character
        } else {
            // successful
            // get a non-filled cell
            OuterCell cell = board.getNonFilledMatchingCell(matchingCells);
            // add matching cell to fill strength
            manager.addToFill(cell);
            // replace middle cell with number in the matching cell
            board.replaceInnerCell(cell);
            //  replace matching cell with another random number
            board.replaceMatchingCell(cell);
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
            String health;
            if (opponent.getHealth() < 0) {
                health = "[" + 0 + "]";
                System.out.printf("%-10s", health);
            } else {
                health = "[" + opponent.getHealth() + "]";
                System.out.printf("%-10s", health);
            }
        }
    }
}

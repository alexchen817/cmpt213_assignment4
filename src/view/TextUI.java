package view;

import model.*;
import model.equipment.rings.Ring;
import model.equipment.weapons.Equipment;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TextUI {
    private GameBoardManager manager;
    private TextUIHelper UIhelper;
    public TextUI(GameBoardManager manager) {
        this.manager = manager;
        UIhelper = new TextUIHelper();
    }

    public void startGame() {
        printWelcome();
        while (true) {
            printBoard();
            processTurn();
            if (allCellsFilled()) {
                System.out.println("Fill complete! Strength is " + manager.getStrength() + ".");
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
                resetBoard(true);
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

    private void resetBoard(boolean playerWon) {
        System.out.println();
        System.out.println("New Game Started");
        System.out.println("================");
        manager.endMatch(playerWon);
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
        while (true) {
            String input = getInput();

            if (handleCommand(input)) {
                // commands do not count as turn
                return;
            }

            // try and parse a number
            try {
                int number = Integer.parseInt(input);
                validateUserSum(number);
                // exit this loop
                return;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a command or a number");
            }
        }
    }

    private boolean handleCommand(String input) {
        if (input.equalsIgnoreCase("gear")) {
            printGear();
            return true;
        }
        if (input.startsWith("cheat")) {
//            processCheat();
            return true;
        }
        if (input.equalsIgnoreCase("new")) {
            startNewGame();
            return true;
        }
        if (input.equalsIgnoreCase("stats")) {
            printStats();
            return true;
        }
        // input is not a command
        return false;
    }

    private void startNewGame() {
        resetBoard(false);
    }

    private void printStats() {
        Stats stats = manager.getStats();
        System.out.println("Equipment Activations:");
        for (Map.Entry<String, Integer> entry : stats.getEquipmentActivations().entrySet()) {
            System.out.printf("%-20s %d%n", entry.getKey(), entry.getValue());
        }

        System.out.println("\nMatches:");
        System.out.printf("Won  %d\n", stats.getMatchesWon());
        System.out.printf("Lost %d\n", stats.getMatchesLost());

        System.out.println("\nTotal Damage:");
        System.out.printf("Done     %d\n", stats.getTotalDamageDone());
        System.out.printf("Received %d\n", stats.getTotalDamageReceived());

        System.out.printf("Fills Completed %d\n", stats.getFillsCompleted());
    }

    private void printGear() {
        UserCharacter userCharacter = manager.getUserCharacter();
        System.out.println("Weapon Equipped: " + userCharacter.getWeapon().getName());
        int ringNum = 1;
        if (!userCharacter.getRingsList().isEmpty()) {
            for (Ring r : userCharacter.getRingsList()) {
                System.out.println("ring " + ringNum + ": " + r.getName());
            }
        } else {
            System.out.println("No Rings Equipped!");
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
        System.out.print("Enter a sum/command: ");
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

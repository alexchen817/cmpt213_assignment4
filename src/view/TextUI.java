package view;

import model.*;
import model.equipment.rings.Ring;
import model.equipment.Equipment;
import model.equipment.weapons.NullWeapon;
import model.equipment.weapons.Weapon;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class TextUI {
    private GameBoardManager manager;
    private TextUIHelper UIhelper;
    public TextUI(GameBoardManager manager) {
        this.manager = manager;
        UIhelper = new TextUIHelper();
        registerObserver();
    }

    private void registerObserver() {
        manager.addObserver(new GameObserver() {
            @Override
            public void onGameEvent(GameEvent event) {
                switch (event.getType()) {
                    case WEAPON_ACTIVATED:
                        System.out.println(event.getSource() + " activated.");
                        break;
                    case MATCH_ENDED:
                        break;
                    case DAMAGE_DEALT:
                        String target = event.getSource();
                        int dmg = event.getValue();
                        String pos = "Unknown";
                        if (target.equals("Opponent 0")) pos = "Left";
                        else if (target.equals("Opponent 1")) pos = "Middle";
                        else if (target.equals("Opponent 2")) pos = "Right";
                        System.out.println("Hits " + pos + " Opponent for " + dmg);
                        break;
                    case FILL_COMPLETED:
                        break;
                }
            }
        });
    }

    public void startGame() {
        printWelcome();
        while (true) {
            printBoard();
            processTurn();
            if (allCellsFilled()) {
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
                startNewRound();
                // skip checks below
                continue;
            }
            if (userIsDead()) {
                System.out.println("You Lose! Making New Game...");
                startNewRound();
                continue;
            }
            // spacing
            System.out.println();
        }
    }

    private boolean userIsDead() {
        return manager.getUserCharacter().getHealth() <= 0;
    }

    private void handleRingReward(Equipment reward) {
        UserCharacter userCharacter = manager.getUserCharacter();
        System.out.println("Ring Inventory Full! Please select a ring to replace:");
        for (int i = 0; i < userCharacter.getRingsSize(); i++) {
            System.out.println(i + ". " + userCharacter.getRingsList().get(i));
        }
    }

    private void startNewRound() {
        System.out.println("\nNew Game Started");
        System.out.println("================");
        // finish the previous match first
        manager.finishMatch(false);
        // then create a fresh board
        manager.createNewGameBoard();
    }

    private void handleEquipment(Equipment reward) {
        UserCharacter userCharacter = manager.getUserCharacter();
        System.out.print("Would you like to equip this item? (Y/N): ");
        String input = promptYN();

        if (!input.equalsIgnoreCase("y")) {
            System.out.println(reward.getName() + " discarded");
            return;
        }

        if (reward instanceof Ring && userCharacter.getRingsSize() == 3) {
            System.out.println("You already have 3 rings. Please select a ring to replace:");
            for (int i = 0; i < userCharacter.getRingsSize(); i++) {
                System.out.println(i + 1 + ": " + userCharacter.getRingsList().get(i).getName());
            }
            int idxChoice = promptRingIndex();
            userCharacter.replaceRing((Ring)reward, idxChoice - 1);
            System.out.println("Replaced ring at slot " + idxChoice + " with " + reward.getName());
        } else {
            userCharacter.addEquipment(reward);
            System.out.println("Equipped " + reward.getName());
        }
    }

    private int promptRingIndex() {
        System.out.print("Enter the number of the ring to replace: ");
        String choice = UIhelper.getInput();
        UserCharacter userCharacter = manager.getUserCharacter();
        while (Integer.parseInt(choice) < 1 || Integer.parseInt(choice)
                                            > userCharacter.getRingsSize()) {
            System.out.print("Invalid Entry, Try a number between 1 and 3: ");
            choice = UIhelper.getInput();
        }
        return Integer.parseInt(choice);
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
        manager.resetFill(true);
    }

    int calculateRingBonus(int baseDamage) {
        UserCharacter userCharacter = manager.getUserCharacter();
        double ringBonus = 0.0;
        for (Ring r : userCharacter.getRingsList()) {
            double bonus = r.checkBonus(baseDamage);
            if (bonus > 0.0) {
                System.out.println(r.getName() + " adds " + (int)(bonus * 100) + "% bonus damage.");
                ringBonus += bonus;
            }
        }
        baseDamage = (int)(baseDamage * (ringBonus + 1));
        return baseDamage;
    }

    private void damageOpponent() {
        int idx = manager.getBoard().getPrimaryTargetIndex();
        int baseDamage = manager.getStrength();
        System.out.println("Fill Complete! Strength is " + baseDamage + ".");
        UserCharacter userCharacter = manager.getUserCharacter();
        Weapon weapon = userCharacter.getWeapon();

        baseDamage = calculateRingBonus(baseDamage);

        int[] dmgArr = manager.applyWeapon(baseDamage);

        attackOpponents(dmgArr);
    }

    private void attackOpponents(int[] dmgArr) {
        // attack!
        for (int i = 0; i < 3; i++) {
            int dmg = dmgArr[i];
            if (dmg <= 0) continue;
            String pos = getOpponentPos(i);
            if (manager.isOpponentDead(i)) {
                System.out.println("Missed " + pos + " Opponent.");
            } else {
                System.out.println("Hits " + pos + " Opponent for " + dmg);
                manager.damageOpponent(i, dmg);
            }
            if (manager.isOpponentDead(i)) {
                System.out.println("Kills " + pos + " Opponent!");
            }
        }
    }

    private String getOpponentPos(int idx) {
        return switch (idx) {
            case 0 -> "Left";
            case 1 -> "Middle";
            case 2 -> "Right";
            default -> throw new IllegalStateException("Unexpected value: " + idx);
        };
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
            processCheat(input);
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

    private void processCheat(String input) {
        String[] partsOfString = input.split("\\s");
        if (partsOfString.length < 2) {
            System.out.println("Invalid Cheat command");
            return;
        }

        String subCheatCommand = partsOfString[1];
        
        switch (subCheatCommand) {
            case "lowhealth" -> cheatLowHealth();
            case "highhealth" -> cheatHighHealth();
            case "weapon" -> cheatWeapon(partsOfString);
            case "rings" -> cheatRings(partsOfString);
            case "max" -> cheatMax(partsOfString);
            default -> System.out.println("Unknown cheat command.");
        }
    }

    private void cheatMax(String[] partsOfString) {
        if (partsOfString.length < 3) {
            System.out.println("Need to specify max value");
            return;
        }
        try {
            int maxValue = Integer.parseInt(partsOfString[2]);
            setMaxBoardValue(maxValue);
            System.out.println("set new board max to " + maxValue);
        } catch (NumberFormatException e) {
            System.out.println("Invalid max value");
        }
    }

    private void setMaxBoardValue(int maxValue) {
        manager.getBoard().setMaxBoardValue(maxValue);
    }

    private void cheatRings(String[] partsOfString) {
        if (partsOfString.length != 5) {
            System.out.println("Need to specify 3 rings");
            return;
        }
        List<Integer> ringIndecies = new ArrayList<>();
        ringIndecies.add(Integer.parseInt(partsOfString[2]));
        ringIndecies.add(Integer.parseInt(partsOfString[3]));
        ringIndecies.add(Integer.parseInt(partsOfString[4]));
        boolean invalid = false;
        for (int ringIdx : ringIndecies) {
            if (ringIdx < 0 || ringIdx > 6) {
                invalid = true;
                break;
            }
        }
        if (invalid) {
            System.out.println("invalid ring indecies (0-6)");
        } else {
            // equip!
            equipRingsCheat(ringIndecies.get(0), ringIndecies.get(1), ringIndecies.get(2));
        }
    }

    private void equipRingsCheat(int ring1, int ring2, int ring3) {
        manager.EquipRingsCheat(ring1, ring2, ring3);
    }

    private void cheatWeapon(String[] partsOfString) {
        if (partsOfString.length < 3) {
            System.out.println("Specify a weapon number.");
            return;
        }
        try {
            int weaponNum = Integer.parseInt(partsOfString[2]);
            equipWeaponCheat(weaponNum);
        } catch (NumberFormatException e) {
            System.out.println("Invalid weapon number (0-6");
        }
    }

    private void equipWeaponCheat(int weaponNum) {
        if (weaponNum == 0) {
            System.out.println("Removing weapon.");
            manager.getUserCharacter().removeWeapon();
            return;
        }
        if (weaponNum < 1 || weaponNum > 6) {
            System.out.println("Invalid weapon index, aborting cheat command");
            return;
        }
        manager.EquipWeaponCheat(weaponNum);
    }

    private void cheatHighHealth() {
        System.out.println("Setting high opponent health");
        manager.cheatHighHealth();
    }

    private void cheatLowHealth() {
        System.out.println("Setting low opponent health");
        manager.cheatLowHealth();
    }


    private void startNewGame() {
        startNewRound();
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
                ringNum++;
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
            System.out.println("Invalid move: Sum " + sum + " does not match any available cell.");
            int damageReceived = manager.opponentAttackUser();
            if (damageReceived > 0) {
                System.out.println("One opponent hits user for " + damageReceived + "!");
            }
            // return to avoid double attack
            return;
        }
        // successful
        // get a non-filled cell
        OuterCell cell = board.getNonFilledMatchingCell(matchingCells);
        // add matching cell to fill strength
        manager.addToFill(cell);
        // replace middle cell with number in the matching cell
        board.replaceInnerCell(cell);
        //  replace matching cell with another random number
        board.replaceMatchingCell(cell);
        boolean opponentAttacked = manager.handleOpponentTurn();
        if (opponentAttacked) {
            System.out.println("One Opponent Randomly hits user for "
                                + manager.getBoard().getDAMAGE() + ".");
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

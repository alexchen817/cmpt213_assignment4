package model;

import model.equipment.weapons.Equipment;
import model.equipment.weapons.EquipmentRandomizer;
import model.equipment.weapons.Weapon;

import java.util.List;

public class GameBoardManager {

    private GameBoard gameBoard;
    private int strength;
    private UserCharacter userCharacter;

    public GameBoardManager() {
        gameBoard = new GameBoard();
        this.strength = 0;
        int userHealth = 1000;
        userCharacter = new UserCharacter(userHealth);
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


    public void addToFill(OuterCell cell) {
        if (gameBoard.getFillHistory().isEmpty()) {
            gameBoard.startFill();
        }
        cell.setFilled();
        strength += cell.getValue();
        gameBoard.addToFillHistory(cell.getValue());
        gameBoard.setLastFilledCellIndex(gameBoard.getCellIdx(cell));
    }

    public UserCharacter getUserCharacter() {
        return this.userCharacter;
    }

    public void clearFill() {
        for (OuterCell cell : getBoard().getOuterCellList()) {
            cell.resetFilled();
        }
        this.strength = 0;
        gameBoard.resetFillStats();
    }

    public void defaultFillDamage(int idx) {
        // check which index to damage an opponent.
        List<Opponent> opponents = gameBoard.getOpponents();
        decrementHealth(opponents.get(gameBoard.getPrimaryTargetIndex()));
    }

    private void decrementHealth(Opponent opponent) {
        opponent.decrementHealth(this.strength);
    }

    // method for the ui to easily get the opponents from manager
    public List<Opponent> getOpponents() {
        return gameBoard.getOpponents();
    }

    public void getRandomWeapon() {
        Equipment randomEquipment = EquipmentRandomizer.getRandomWeapon();
        if (randomEquipment instanceof Weapon) {

        } else {
            userCharacter.addRing();
        }
    }
}

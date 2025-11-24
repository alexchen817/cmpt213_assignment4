package model;

import model.equipment.rings.Ring;
import model.equipment.weapons.Equipment;
import model.equipment.EquipmentRandomizer;
import model.equipment.rings.Ring;
import model.equipment.weapons.Equipment;
import model.equipment.weapons.Weapon;

import java.util.ArrayList;
import java.util.List;

public class GameBoardManager {

    private GameBoard gameBoard;
    private int strength;
    private UserCharacter userCharacter;
    private final int USER_HEALTH = 1000;
    public GameBoardManager() {
        gameBoard = new GameBoard();
        this.strength = 0;
        userCharacter = new UserCharacter(USER_HEALTH);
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
        notifyFillCompleted();
    }

    public void defaultFillDamage(int idx) {
        // check which index to damage an opponent.
        List<Opponent> opponents = gameBoard.getOpponents();
        decrementHealth(opponents.get(gameBoard.getPrimaryTargetIndex()));
    }

    private void decrementHealth(Opponent opponent) {
        opponent.decrementHealth(this.strength);
        notifyDamageDealt(this.strength);
    }

    //ui get opponents form manager with this
    public List<Opponent> getOpponents() {
        return gameBoard.getOpponents();
    }

    public Equipment getRandomEquipment() {
       return EquipmentRandomizer.getRandomEquipment();
    }

    public boolean allOpponentsDead() {
        for (Opponent opponent : getOpponents()) {
            if (opponent.getHealth() >= 0) {
                return false;
            }
        }
        return true;
    }

    public boolean allCellsFilled() {
        GameBoard gameBoard = getBoard();
        for (OuterCell outerCell : gameBoard.getOuterCellList()) {
            if (!outerCell.isFilled()) {
                return false;
            }
        }
        return true;
    }

    public void resetOpponentsHealth() {
        gameBoard.resetOpponentHealth();
    }

    public void resetPlayerHealth() {
        userCharacter.setHealth(USER_HEALTH);
    }

    public boolean checkRingInventoryFull(Equipment reward) {
        boolean ringInvetoryIsFull = false;
        if (reward instanceof Ring) {
            int ringListSize = getUserCharacter().getRingsSize();
            if (ringListSize == 3) {
                ringInvetoryIsFull = true;
            }
        }
        return ringInvetoryIsFull;
    }
}

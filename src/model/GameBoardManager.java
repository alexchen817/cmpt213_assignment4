package model;

import model.equipment.rings.Ring;
import model.equipment.Equipment;
import model.equipment.weapons.Weapon;
import model.equipment.EquipmentHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoardManager {

    private GameBoard gameBoard;
    private int strength;
    private UserCharacter userCharacter;
    private List<GameObserver> observers;
    private Stats stats;
    private final int USER_STARTING_HEALTH = 1000;
    private int turnCounter = 0;
    private int nextOpponentAttack = 0;

    public GameBoardManager() {
        gameBoard = new GameBoard();
        this.strength = 0;
        userCharacter = new UserCharacter(USER_STARTING_HEALTH);
        this.observers = new ArrayList<>();
        stats = new Stats();
        addObserver(stats);
        nextOpponentAttack = getRandomAttackInterval();
    }

    public int calculateRingBonus(int baseDamage) {
        UserCharacter userCharacter = getUserCharacter();
        double ringBonus = 0.0;
        for (Ring r : userCharacter.getRingsList()) {

            double bonus = r.checkBonus(baseDamage);
            if (bonus > 0.0) {
                notifyRingActivated(r);
                System.out.println(r.getName() + " adds " + (int)(bonus * 100) + "% bonus damage.");
                ringBonus += bonus;
            }
        }
        baseDamage = (int)(baseDamage * (ringBonus + 1));
        return baseDamage;
    }

    private int getRandomAttackInterval() {
        int random = new Random().nextInt(6);
        return 3 + random;
    }

    public boolean handleOpponentTurn() {
        turnCounter++;
        // only attack based on turn counter
        if (turnCounter >= nextOpponentAttack) {
            opponentAttackUser();
            turnCounter = 0;
            nextOpponentAttack = getRandomAttackInterval();
            return true;
        }
        return false;
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(GameEvent event) {
        for (GameObserver observer : observers) {
            observer.onGameEvent(event);
        }
    }

    private void notifyWeaponActivated(Weapon weapon) {
        notifyObservers(new GameEvent(EventType.WEAPON_ACTIVATED, weapon.getName(), null, 0));
    }

    private void notifyRingActivated(Ring ring) {
        notifyObservers(new GameEvent(EventType.RING_ACTIVATED, ring.getName(), null, 0));
    }

    private void notifyMatchEnded(boolean playerWon) {
        notifyObservers(new GameEvent(EventType.MATCH_ENDED, "Game", playerWon, 0));
    }

    private void notifyDamageDealt(String target, int amount) {
        notifyObservers(new GameEvent(EventType.DAMAGE_DEALT, target, null, amount));
    }

    private void notifyDamageReceived(int amount) {
        notifyObservers(new GameEvent(EventType.DAMAGE_RECEIVED, "Opponent", null, amount));
    }

    private void notifyFillCompleted() {
        notifyObservers(new GameEvent(EventType.FILL_COMPLETED, "Board", null, 0));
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

    public void resetFill(boolean notifyObservers) {
        for (OuterCell cell : getBoard().getOuterCellList()) {
            cell.resetFilled();
        }
        this.strength = 0;
        gameBoard.resetFillStats();
        if (notifyObservers) {
            notifyFillCompleted();
        }
    }

    public void damageOpponent(int idx, int strength) {
        // check which index to damage an opponent.
        List<Opponent> opponents = gameBoard.getOpponents();
        decrementHealth(opponents.get(idx), strength, idx);
    }

    private void decrementHealth(Opponent opponent, int strength, int idx) {
        opponent.decrementHealth(strength);
        notifyDamageDealt("Opponent " + idx, strength);
    }

    //ui get opponents from manager with this
    public List<Opponent> getOpponents() {
        return gameBoard.getOpponents();
    }

    public Equipment getRandomEquipment() {
       return EquipmentHelper.getRandomEquipment();
    }

    public int[] applyWeapon(int baseDamage) {
        Weapon weapon = userCharacter.getWeapon();
        notifyWeaponActivated(weapon);

        int[] dmg = weapon.apply(baseDamage, gameBoard);

        //calc total dmg
        int totalDmg = 0;
        for (int d : dmg) {
            totalDmg += d;
        }

        return dmg;
    }

    public boolean allOpponentsDead() {
        for (Opponent opponent : getOpponents()) {
            if (opponent.getHealth() > 0) {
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
        userCharacter.setHealth(USER_STARTING_HEALTH);
    }

    public boolean checkRingInventoryFull(Equipment reward) {
        boolean ringInventoryIsFull = false;
        if (reward instanceof Ring) {
            int ringListSize = getUserCharacter().getRingsSize();
            if (ringListSize == 3) {
                ringInventoryIsFull = true;
            }
        }
        return ringInventoryIsFull;
    }

    public Stats getStats() {
        return this.stats;
    }

    public void finishMatch(boolean playerWon) {
        notifyMatchEnded(playerWon);
        resetPlayerHealth();
        resetOpponentsHealth();
        resetFill(false);
    }

    public void EquipWeaponCheat(int weaponNum) {
        // get the weapon from the list
        Equipment equipment = EquipmentHelper.getEquipment(weaponNum - 1);
        getUserCharacter().addEquipment(equipment);
    }

    public void cheatHighHealth() {
        int newHealth = 1000;
        gameBoard.setOpponentHealth(newHealth);
    }

    public void cheatLowHealth() {
        int newHealth = 10;
        gameBoard.setOpponentHealth(newHealth);
    }

    public void EquipRingsCheat(int ring1, int ring2, int ring3) {
        // index where weapons end
        int offset = 5;
        // first clear the rings
        userCharacter.clearRings();
        // only add if nonzero
        if (ring1 != 0) {
            userCharacter.addEquipment(EquipmentHelper.getEquipment(ring1 + offset));
        }
        if (ring2 != 0) {
            userCharacter.addEquipment(EquipmentHelper.getEquipment(ring2 + offset));
        }
        if (ring3 != 0) {
            userCharacter.addEquipment(EquipmentHelper.getEquipment(ring3 + offset));
        }
    }

    public boolean isOpponentDead(int i) {
        return gameBoard.getOpponents().get(i).getHealth() <= 0;
    }

    public int opponentAttackUser() {
        if (allOpponentsDead()) return 0;
        userCharacter.decrementHealth(gameBoard.getDAMAGE());
        notifyDamageReceived(gameBoard.getDAMAGE());
        return gameBoard.getDAMAGE();
    }

    public void createNewGameBoard() {
        this.gameBoard = new GameBoard();
        this.turnCounter = 0;
        this.nextOpponentAttack = getRandomAttackInterval();
    }
}

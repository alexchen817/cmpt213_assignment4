package model;

import model.equipment.rings.Ring;
import model.equipment.weapons.Weapon;

import java.util.HashMap;
import java.util.Map;

public class Stats implements GameObserver {
    private Map<String, Integer> equipmentActivations;
    private int matchesWon;
    private int matchesLost;
    private long totalDamageDone;
    private long totalDamageReceived;
    private int fillsCompleted;

    public Stats() {
        equipmentActivations = new HashMap<>();
        matchesWon = 0;
        matchesLost = 0;
        totalDamageDone = 0;
        totalDamageReceived = 0;
        fillsCompleted = 0;
    }

    @Override
    public void onWeaponActivated(Weapon weapon) {
        String name = weapon.getName();
        equipmentActivations.put(name, equipmentActivations.getOrDefault(name, 0) + 1);
    }

    @Override
    public void onRingActivated(Ring ring) {
        String name = ring.getName();
        equipmentActivations.put(name, equipmentActivations.getOrDefault(name, 0) + 1);
    }

    @Override
    public void onMatchEnded(boolean playerWon) {
        if (playerWon) {
            matchesWon++;
        } else {
            matchesLost++;
        }
    }

    @Override
    public void onDamageDealt(int amount) {
        totalDamageDone += amount;
    }

    @Override
    public void onDamageReceived(int amount) {
        totalDamageReceived += amount;
    }

    @Override
    public void onFillCompleted() {
        fillsCompleted++;
    }

    //getters
    public Map<String, Integer> getEquipmentActivations() {
        return equipmentActivations;
    }

    public int getMatchesWon() {
        return matchesWon;
    }

    public int getMatchesLost() {
        return matchesLost;
    }

    public long getTotalDamageDone() {
        return totalDamageDone;
    }

    public long getTotalDamageReceived() {
        return totalDamageReceived;
    }

    public int getFillsCompleted() {
        return fillsCompleted;
    }
}

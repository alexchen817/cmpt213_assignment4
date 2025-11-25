package model;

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
    public void onGameEvent(GameEvent event) {
        switch (event.getType()) {
            case WEAPON_ACTIVATED:
                String weaponName = event.getSource();
                equipmentActivations.put(weaponName, equipmentActivations.getOrDefault(weaponName, 0) + 1);
                break;
            case RING_ACTIVATED:
                String ringName = event.getSource();
                equipmentActivations.put(ringName, equipmentActivations.getOrDefault(ringName, 0) + 1);
                break;
            case MATCH_ENDED:
                boolean playerWon = (boolean) event.getData();
                if (playerWon) {
                    matchesWon++;
                } else {
                    matchesLost++;
                }
                break;
            case DAMAGE_DEALT:
                totalDamageDone += event.getValue();
                break;
            case DAMAGE_RECEIVED:
                totalDamageReceived += event.getValue();
                break;
            case FILL_COMPLETED:
                fillsCompleted++;
                break;
        }
    }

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

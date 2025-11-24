package model.equipment.weapons;

import model.GameBoard;
import model.Opponent;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LightningWand implements Weapon {
    @Override
    public String getName() {
        return "Lightning Wand";
    }

    @Override
    public int[] apply(int baseDamage, GameBoard board) {
        int[] dmg = new int[3];
        int primary = board.getPrimaryTargetIndex();
        if (primary >= 0 && primary < 3) {
            dmg[primary] = baseDamage;
        }
        if (board.getFillDuration() < 10000) {
            List<Opponent> opponents = board.getOpponents();
            List<Integer> aliveIndices = new ArrayList<>();
            for (int i = 0; i < opponents.size(); i++) {
                if (opponents.get(i).getHealth() > 0) {
                    aliveIndices.add(i);
                }
            }
            if (!aliveIndices.isEmpty()) {
                Random rand = board.getRandomGenerator();
                int randomIndex = rand.nextInt(aliveIndices.size());
                int additionalTarget = aliveIndices.get(randomIndex);
                dmg[additionalTarget] += baseDamage;
            }
        }
        return dmg;
    }
}

package model.equipment.weapons;

import model.GameBoard;

public class StoneHammer implements Weapon {
    @Override
    public String getName() {
        return "Stone Hammer";
    }
    @Override
    public int[] apply(int baseDamage, GameBoard board) {
        int[] dmg = new int[3];
        if (board.getFillHistory().size() >= 10) {
            int reducedDamage = (int) (baseDamage * 0.8);
            dmg[0] = reducedDamage;
            dmg[1] = reducedDamage;
            dmg[2] = reducedDamage;
        } else {
            // Normal attack
            int primary = board.getPrimaryTargetIndex();
            if (primary >= 0 && primary < 3) {
                dmg[primary] = baseDamage;
            }
        }
        return dmg;
    }
}

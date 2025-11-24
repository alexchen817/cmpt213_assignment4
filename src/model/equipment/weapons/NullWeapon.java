package model.equipment.weapons;

import model.GameBoard;

public class NullWeapon implements Weapon {
    @Override
    public String getName() {
        return "No Weapon";
    }

    @Override
    public int[] apply(int baseDamage, GameBoard board) {
        int[] dmg = new int[3];
        int primary = board.getPrimaryTargetIndex();
        if (primary >= 0 && primary < 3) {
            dmg[primary] = baseDamage;
        }
        return dmg;
    }
}

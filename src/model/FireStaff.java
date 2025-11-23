package model;

import java.util.List;

public class FireStaff implements Weapon {
    @Override
    public String getName() {
        return "Fire Staff";
    }

    @Override
    public int[] apply(int baseDamage, GameBoardManager manager) {
        GameBoard board = manager.getBoard();
        int[] dmg = new int[3];
        int primary = manager.getPrimaryTargetIndex();
        
        if (board.getFillHistory().size() >= 15) {
            if (primary >= 0 && primary < 3) {
                dmg[primary] = baseDamage;

                if (primary - 1 >= 0) {
                    dmg[primary - 1] = baseDamage / 2;
                }
                if (primary + 1 < 3) {
                    dmg[primary + 1] = baseDamage / 2;
                }
            }
        } else {
            if (primary >= 0 && primary < 3) {
                dmg[primary] = baseDamage;
            }
        }
        return dmg;
    }
}

package model;

import java.util.List;

public class DiamondSword implements Weapon {
    @Override
    public String getName() {
        return "Diamond Sword";
    }

    @Override
    public int[] apply(int baseDamage, GameBoardManager manager) {
        GameBoard board = manager.getBoard();
        int[] dmg = new int[3];
        int primary = manager.getPrimaryTargetIndex();

        
        List<Integer> history = board.getFillHistory();
        boolean isDescending = true;
        if (history.size() > 2) {
            for (int i = 0; i < history.size() - 1; i++) {
                if (history.get(i) < history.get(i + 1)) {
                    isDescending = false;
                    break;
                }
            }
        }

        if (isDescending) {
            if (primary >= 0 && primary < 3) {
                dmg[primary] = baseDamage;
                
                int sideDamage =(int)(baseDamage * 0.75);
                // Side targets
                if (primary - 1 >= 0) {
                    dmg[primary - 1] = sideDamage;
                }
                if (primary + 1 < 3) {
                    dmg[primary + 1] = sideDamage;
                }
            }
        } else { //norm atk
            if (primary >= 0 && primary < 3) {
                dmg[primary] = baseDamage;
            }
        }
        return dmg;
    }
}

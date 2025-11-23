package model;

import java.util.List;

public class FrostBow implements Weapon {
    @Override
    public String getName() {
        return "Frost Bow";
    }

    @Override
    public int[] apply(int baseDamage, GameBoardManager manager) {
        GameBoard board = manager.getBoard();
        int[] dmg = new int[3];
        
        List<Integer> history = board.getFillHistory();
        boolean isAscending = true;
        if (history.size() > 2) {
            for (int i = 0; i < history.size() - 1; i++) {
                if (history.get(i) > history.get(i + 1)) {
                    isAscending = false;
                    break;
                }
            }
        }

        //special atk
        if (isAscending) {
            dmg[0] = baseDamage;
            dmg[1] = baseDamage;
            dmg[2] = baseDamage;
        } else { //normal atk
            int primary = manager.getPrimaryTargetIndex();
            if (primary >= 0 && primary < 3) {
                dmg[primary] = baseDamage;
            }
        }
        return dmg;
    }
}

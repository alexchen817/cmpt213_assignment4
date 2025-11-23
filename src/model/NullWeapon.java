package model;

public class NullWeapon implements Weapon {
    @Override
    public String getName() {
        return "No Weapon";
    }

    @Override
    public int[] apply(int baseDamage, GameBoardManager manager) {
        GameBoard board = manager.getBoard();
        int[] dmg = new int[3];
        int primary = manager.getPrimaryTargetIndex();
        if (primary >= 0 && primary < 3) {
            dmg[primary] = baseDamage;
        }
        return dmg;
    }
}

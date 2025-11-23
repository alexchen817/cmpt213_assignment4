package model;

public interface Weapon {
    String getName();

    int[] apply(int baseDamage, GameBoardManager manager);
}

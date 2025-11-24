package model.equipment.weapons;

import model.GameBoard;

public interface Weapon extends Equipment {
    // getName exists in Equipment
    int[] apply(int baseDamage, GameBoard board);
}

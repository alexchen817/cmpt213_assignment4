package model.equipment.weapons;

import model.GameBoard;
import model.equipment.Equipment;

public interface Weapon extends Equipment {
    // getName exists in Equipment
    int[] apply(int baseDamage, GameBoard board);
}

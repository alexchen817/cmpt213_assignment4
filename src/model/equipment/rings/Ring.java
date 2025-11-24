package model.equipment.rings;

import model.equipment.weapons.Equipment;

public interface Ring extends Equipment {
    // getName Exists in Equipment
    double checkBonus(int fillStrength);
}

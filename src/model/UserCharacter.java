package model;


import model.equipment.weapons.Equipment;
import model.equipment.weapons.NullWeapon;
import model.equipment.rings.Ring;
import model.equipment.weapons.Weapon;

import java.util.ArrayList;
import java.util.List;

public class UserCharacter extends GameCharacter {
    // health is inherited from GameCharacter
    Weapon weapon;
    List<Ring> rings;
    public UserCharacter(int health) {
        super(health);
        weapon = new NullWeapon();
        rings = new ArrayList<>();
    }

    public void addRing(Ring newRing) {
        if (rings.size() < 3) {
            rings.add(newRing);
        }
    }

    public void addEquipment(Equipment randomEquipment) {
        if (randomEquipment instanceof Weapon w) {
            weapon = w;
        } else if (randomEquipment instanceof Ring r) {
            addRing(r);
        }
    }
}

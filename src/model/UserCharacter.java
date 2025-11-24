package model;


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

    public void addRing() {
    }
}

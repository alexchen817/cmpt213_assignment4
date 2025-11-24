package model;

import model.equipment.weapons.Equipment;
import model.equipment.weapons.NullWeapon;
import model.equipment.rings.Ring;
import model.equipment.weapons.Weapon;

import java.util.ArrayList;
import java.util.List;

public class UserCharacter extends GameCharacter {
    private Weapon weapon;
    private List<Ring> rings;

    public UserCharacter(int health) {
        super(health);
        weapon = new NullWeapon();
        rings = new ArrayList<>();
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public Weapon getWeapon() {
        return this.weapon;
    }

    public void addRing(Ring ring) {
        if (rings.size() < 3) {
            rings.add(ring);
        }
    }

    private void replaceRing(Ring r) {

    }
    public void addEquipment(Equipment randomEquipment) {
        if (randomEquipment instanceof Weapon w) {
            weapon = w;
        } else if (randomEquipment instanceof Ring r) {
            if (rings.size() == 3) {
                replaceRing(r);
            }
            addRing(r);
        }
    }


    public void removeAllRings() {
        rings.clear();
    }

    public int getRingsSize() {
        return this.rings.size();
    }

    public List<Ring> getRingsList() {
        return this.rings;
    }
}

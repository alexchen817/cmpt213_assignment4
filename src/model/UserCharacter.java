package model;


public class PlayerUnit {
    private int health;
    Weapon weapon;

    public PlayerUnit() {
        health = 1000;
        weapon = new NullWeapon();
    }
}

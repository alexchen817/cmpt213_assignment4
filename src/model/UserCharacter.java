package model;


public class UserCharacter {
    private int health;
    Weapon weapon;

    public UserCharacter() {
        health = 1000;
        weapon = new NullWeapon();
    }

    public int getHealth() {
        return this.health;
    }
}

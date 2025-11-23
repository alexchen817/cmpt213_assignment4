package model;


public class UserCharacter extends GameCharacter {
    // health is inherited from GameCharacter
    Weapon weapon;

    public UserCharacter(int health) {
        super(health);
        weapon = new NullWeapon();
    }
}

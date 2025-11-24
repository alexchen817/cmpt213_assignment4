package model;

public class GameCharacter {
    private int health;

    public GameCharacter(int health) {
        this.health = health;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }
    public void decrementHealth(int damage) {
        this.health -= damage;
    }
}

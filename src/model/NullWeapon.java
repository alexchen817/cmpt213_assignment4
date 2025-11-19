package model;

public class NullWeapon implements Weapon {
    private final String name;

    public NullWeapon() {
        name = "No Weapon";
    }

    public String getName() {
        return name;
    }

    @Override
    public void doDamageEffect() {
        // do nothing because null
    }
}

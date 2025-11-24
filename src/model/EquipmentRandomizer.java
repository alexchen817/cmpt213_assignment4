package model;

import java.util.List;
import java.util.Random;

public class EquipmentRandomizer {
    private final Random randomizer = new Random();
    private final static List<Equipment> EQUIPMENT_LIST = List.of(
        new FireStaff(),
        new FrostBow(),
        new LightningWand(),
        new SparkleDagger(),
        new StoneHammer()
    );

    public static Equipment getRandomWeapon() {

    }
}

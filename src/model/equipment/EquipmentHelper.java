package model.equipment;

import model.equipment.rings.*;
import model.equipment.weapons.*;

import java.util.List;
import java.util.Random;

public class EquipmentHelper {
    private static final Random randomizer = new Random();
    private final static List<Equipment> EQUIPMENT_LIST = List.of(
        new LightningWand(),
        new FireStaff(),
        new FrostBow(),
        new StoneHammer(),
        new DiamondSword(),
        new SparkleDagger(),
        new TheBigOne(),
        new TheLittleOne(),
        new RingOfTenacity(),
        new RingOfMeh(),
        new ThePrimeDirective(),
        new TheTwoRing()
    );

    public static Equipment getRandomEquipment() {
        return EQUIPMENT_LIST.get(randomizer.nextInt(EQUIPMENT_LIST.size()));
    }

    public static Equipment getEquipment(int idx) {
        return EQUIPMENT_LIST.get(idx);
    }
}

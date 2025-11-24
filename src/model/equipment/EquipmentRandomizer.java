package model.equipment;

import model.equipment.rings.*;
import model.equipment.weapons.*;

import java.util.List;
import java.util.Random;

public class EquipmentRandomizer {
    private static final Random randomizer = new Random();
    private final static List<Equipment> EQUIPMENT_LIST = List.of(
        new FireStaff(),
        new FrostBow(),
        new LightningWand(),
        new SparkleDagger(),
        new StoneHammer(),
        new DiamondSword(),
        new RingOfMeh(),
        new RingOfTenacity(),
        new TheBigOne(),
        new TheLittleOne(),
        new ThePrimeDirective(),
        new TheTwoRing()
    );

    public static Equipment getRandomEquipment() {
        return EQUIPMENT_LIST.get(randomizer.nextInt(EQUIPMENT_LIST.size()));
    }
}

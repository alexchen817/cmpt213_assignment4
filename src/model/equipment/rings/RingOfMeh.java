package model.equipment.rings;

public class RingOfMeh implements Ring {
    @Override
    public String getName() {
        return "Ring of Meh";
    }

    @Override
    public double checkBonus(int fillStrength) {
        if (fillStrength % 5 == 0) {
            return 0.1;
        }
        return 0.0;
    }
}

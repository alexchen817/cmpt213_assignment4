package model.equipment.rings;

public class RingOfTenacity implements Ring {
    @Override
    public String getName() {
        return "Ring of Ten-acity";
    }

    @Override
    public double checkBonus(int fillStrength) {
        if (fillStrength % 10 == 0) {
            return 0.5;
        }
        return 0.0;
    }
}

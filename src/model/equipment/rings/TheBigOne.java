package model.equipment.rings;

public class TheBigOne implements Ring {
    @Override
    public String getName() {
        return "The Big One";
    }

    @Override
    public double checkBonus(int fillStrength) {
        if (fillStrength >= 160) {
            return 0.5;
        }
        return 0.0;
    }
}

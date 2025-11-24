package model.equipment.rings;

public class TheLittleOne implements Ring {
    @Override
    public String getName() {
        return "The Little One";
    }

    @Override
    public double checkBonus(int fillStrength) {
        if (fillStrength <= 90) {
            return 0.5;
        }
        return 0.0;
    }
}

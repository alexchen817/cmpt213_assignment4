package model.equipment.rings;

public class TheTwoRing implements Ring {
    @Override
    public String getName() {
        return "The Two Ring";
    }

    @Override
    public double checkBonus(int fillStrength) {
        if (isPowerOfTwo(fillStrength)) {
            return 10.0;
        }
        return 0.0;
    }

    private boolean isPowerOfTwo(int n) {
        if (n <= 0) return false;
        return (n & (n - 1)) == 0;
    }
}

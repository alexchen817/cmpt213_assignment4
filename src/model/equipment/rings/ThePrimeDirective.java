package model.equipment.rings;

public class ThePrimeDirective implements Ring {
    @Override
    public String getName() {
        return "The Prime Directive";
    }

    @Override
    public double checkBonus(int fillStrength) {
        if (isPrime(fillStrength)) {
            return 1.0;
        }
        return 0.0;
    }

    private boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

package model;

public class Cell {
    private int value;

    public Cell(int value) {
        this.value = value;
    }

    public void setValue(int newValue) {
        this.value = newValue;
    }

    public int getValue() {
        return this.value;
    }

    public boolean isFilled() {
        return false;
    }
}

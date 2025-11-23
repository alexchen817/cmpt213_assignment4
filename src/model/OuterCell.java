package model;

public class OuterCell extends Cell {
    // contains value : int as inherited field

    private boolean isFilled;

    public OuterCell(int value) {
        super(value);
        this.isFilled = false;
    }

    @Override
    public boolean isFilled() {
        return isFilled;
    }

    public void setFilled() {
        this.isFilled = true;
    }

    public void resetFilled() {
        this.isFilled = false;
    }
}

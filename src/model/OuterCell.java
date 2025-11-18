package model;

public class OuterCell extends Cell {
    // contains value : int as inherited field

    private boolean isFilled;

    public OuterCell(int value) {
        super(value);
        this.isFilled = false;
    }

    public boolean isFilled() {
        return isFilled;
    }

    public void setFilled(boolean filled) {
        isFilled = filled;
    }
}

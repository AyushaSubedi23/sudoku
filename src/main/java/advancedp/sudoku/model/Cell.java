package advancedp.sudoku.model;

public class Cell {
    private int value;
    private final boolean given;

    public Cell(int value, boolean given) {
        this.value = value;
        this.given = given;
    }

    public int getValue() {
        return value;
    }

    public boolean isGiven() {
        return given;
    }


    public void setValue(int value) {
        if (given) {
            throw new IllegalStateException("Cannot change a given cell");
        }
        if (value < 0 || value > 9) {
            throw new IllegalArgumentException("Value must be 0-9");
        }
        this.value = value;
    }
}

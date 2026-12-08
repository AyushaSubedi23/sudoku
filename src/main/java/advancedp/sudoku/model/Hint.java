package advancedp.sudoku.model;

public class Hint {
    private final int row;
    private final int col;
    private final int value;
    private final String explanation;

    public Hint(int row, int col, int value, String explanation) {
        this.row = row;
        this.col = col;
        this.value = value;
        this.explanation = explanation;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public int getValue() { return value; }
    public String getExplanation() { return explanation; }
}
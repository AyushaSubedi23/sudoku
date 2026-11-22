package advancedp.sudoku.model;

public class Board {
    public static final int SIZE = 9;
    private final Cell[][] cells = new Cell[SIZE][SIZE];

    public Board() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                cells[r][c] = new Cell(0, false);
            }
        }
    }

    public int getValue(int row, int col) {
        return cells[row][col].getValue();
    }
    public void setValue(int row, int col, int value) {
        cells[row][col].setValue(value);
    }
    public void print() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                int v = cells[r][c].getValue();
                System.out.print((v == 0 ? "." : v) + " ");
            }
            System.out.println();
        }
    }
}


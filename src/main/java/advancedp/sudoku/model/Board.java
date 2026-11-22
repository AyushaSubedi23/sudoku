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

    public boolean isValidPlacement(int row, int col, int value) {
        for (int i = 0; i < SIZE; i++) {
            if (i != col && cells[row][i].getValue() == value) return false; // same row
            if (i != row && cells[i][col].getValue() == value) return false; // same column
        }
        return true;
    }
}



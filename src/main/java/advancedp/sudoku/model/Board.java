package advancedp.sudoku.model;

import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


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
            if (i != col && cells[row][i].getValue() == value) return false;
            if (i != row && cells[i][col].getValue() == value) return false;
        }
        int boxRow = (row / 3) * 3;
        int boxCol = (col / 3) * 3;
        for (int r = boxRow; r < boxRow + 3; r++) {
            for (int c = boxCol; c < boxCol + 3; c++) {
                if ((r != row || c != col) && cells[r][c].getValue() == value) {
                    return false;
                }
            }
        }
        return true;
    }
    public int[] findEmptyCell() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (cells[r][c].getValue() == 0) {
                    return new int[] {r, c};
                }
            }
        }
        return null;
    }

    public boolean solve() {
        int[] spot = findEmptyCell();
        if (spot == null) {
            return true; // no empty cells left, the board is solved
        }
        int row = spot[0];
        int col = spot[1];

        for (int value = 1; value <= 9; value++) {
            if (isValidPlacement(row, col, value)) {
                cells[row][col].setValue(value);   // try it
                if (solve()) {
                    return true;                   // it worked all the way down
                }
                cells[row][col].setValue(0);       // dead end, undo (backtrack)
            }
        }
        return false; // nothing fit here, tell the caller to go back
    }
    public boolean solveRandom() {
        int[] spot = findEmptyCell();
        if (spot == null) {
            return true;
        }
        int row = spot[0];
        int col = spot[1];

        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            numbers.add(i);
        }
        Collections.shuffle(numbers);

        for (int value : numbers) {
            if (isValidPlacement(row, col, value)) {
                cells[row][col].setValue(value);
                if (solveRandom()) {
                    return true;
                }
                cells[row][col].setValue(0);
            }
        }
        return false;
    }
    public void removeCells(int count) {
        Random random = new Random();
        int removed = 0;
        while (removed < count) {
            int r = random.nextInt(SIZE);
            int c = random.nextInt(SIZE);
            if (cells[r][c].getValue() != 0) {
                cells[r][c].setValue(0);
                removed++;
            }
        }
    }
}



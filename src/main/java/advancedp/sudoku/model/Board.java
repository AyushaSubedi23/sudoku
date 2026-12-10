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
    public boolean isGiven(int row, int col) {
        return cells[row][col].isGiven();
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
                    return new int[]{r, c};
                }
            }
        }
        return null;
    }

    public Board lockClues() {
        Board locked = new Board();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                int v = cells[r][c].getValue();
                if (v != 0) {
                    locked.cells[r][c] = new Cell(v, true);
                }
            }
        }
        return locked;
    }

    public boolean isSolved() {
        if (findEmptyCell() != null) {
            return false;
        }
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (!isValidPlacement(r, c, cells[r][c].getValue())) {
                    return false;
                }
            }
        }
        return true;
    }

    public Hint findHint() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (cells[r][c].getValue() != 0) {
                    continue;
                }
                int onlyValue = 0;
                int candidates = 0;
                for (int v = 1; v <= 9; v++) {
                    if (isValidPlacement(r, c, v)) {
                        onlyValue = v;
                        candidates++;
                    }
                }
                if (candidates == 1) {
                    return new Hint(r, c, onlyValue,
                            "Only " + onlyValue + " fits in row " + (r + 1) + ", column " + (c + 1)
                                    + ": every other number already appears in its row, column or box.");
                }
            }
        }
        return null;
    }

    public String toSaveString() {
        StringBuilder values = new StringBuilder();
        StringBuilder givens = new StringBuilder();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                values.append(cells[r][c].getValue());
                givens.append(cells[r][c].isGiven() ? '1' : '0');
            }
        }
        return values + "\n" + givens;
    }

    public static Board fromSaveString(String text) {
        String[] lines = text.split("\n");
        if (lines.length != 2 || lines[0].length() != SIZE * SIZE || lines[1].length() != SIZE * SIZE) {
            throw new IllegalArgumentException("Save data is corrupted");
        }
        Board board = new Board();
        for (int i = 0; i < SIZE * SIZE; i++) {
            int value = lines[0].charAt(i) - '0';
            boolean given = lines[1].charAt(i) == '1';
            board.cells[i / SIZE][i % SIZE] = new Cell(value, given);
        }
        return board;
    }

}



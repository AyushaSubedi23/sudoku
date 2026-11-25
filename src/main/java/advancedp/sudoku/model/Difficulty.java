package advancedp.sudoku.model;

public enum Difficulty {
    EASY(36), MEDIUM(46), HARD(54);

    private final int cellsToRemove;

    Difficulty(int cellsToRemove) {
        this.cellsToRemove = cellsToRemove;
    }

    public int getCellsToRemove() {
        return cellsToRemove;
    }
}
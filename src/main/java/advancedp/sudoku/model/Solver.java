package advancedp.sudoku.model;

import java.util.List;

public abstract class Solver {

    public boolean solve(Board board) {
        int[] spot = board.findEmptyCell();
        if (spot == null) {
            return true;
        }
        int row = spot[0];
        int col = spot[1];

        for (int value : candidateOrder()) {
            if (board.isValidPlacement(row, col, value)) {
                board.setValue(row, col, value);
                if (solve(board)) {
                    return true;
                }
                board.setValue(row, col, 0);
            }
        }
        return false;
    }

    protected abstract List<Integer> candidateOrder();
}
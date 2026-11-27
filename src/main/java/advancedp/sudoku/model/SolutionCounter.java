package advancedp.sudoku.model;

public class SolutionCounter {
    private int count;

    public int countSolutions(Board board, int limit) {
        count = 0;
        search(board, limit);
        return count;
    }

    private void search(Board board, int limit) {
        if (count >= limit) {
            return;
        }
        int[] spot = board.findEmptyCell();
        if (spot == null) {
            count++;
            return;
        }
        int row = spot[0];
        int col = spot[1];
        for (int value = 1; value <= 9; value++) {
            if (board.isValidPlacement(row, col, value)) {
                board.setValue(row, col, value);
                search(board, limit);
                board.setValue(row, col, 0);
            }
        }
    }
}
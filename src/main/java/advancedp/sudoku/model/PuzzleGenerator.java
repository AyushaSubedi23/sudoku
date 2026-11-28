package advancedp.sudoku.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PuzzleGenerator {

    public Board generate(Difficulty difficulty) {
        Board board = new Board();
        new RandomSolver().solve(board);

        List<int[]> positions = new ArrayList<>();
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                positions.add(new int[] {r, c});
            }
        }
        Collections.shuffle(positions);

        SolutionCounter counter = new SolutionCounter();
        int removed = 0;
        for (int[] pos : positions) {
            if (removed >= difficulty.getCellsToRemove()) {
                break;
            }
            int row = pos[0];
            int col = pos[1];
            int backup = board.getValue(row, col);
            board.setValue(row, col, 0);
            if (counter.countSolutions(board, 2) == 1) {
                removed++;
            } else {
                board.setValue(row, col, backup);
            }
        }
        return board.lockClues();
    }
}
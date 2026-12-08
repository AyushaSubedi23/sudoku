package advancedp.sudoku.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    @Test
    void emptyBoardHasNoValues() {
        Board board = new Board();
        assertEquals(0, board.getValue(4, 4));
    }

    @Test
    void rejectsSameNumberInRow() {
        Board board = new Board();
        board.setValue(0, 0, 5);
        assertFalse(board.isValidPlacement(0, 5, 5));
    }

    @Test
    void rejectsSameNumberInBox() {
        Board board = new Board();
        board.setValue(0, 0, 5);
        assertFalse(board.isValidPlacement(1, 1, 5));
    }

    @Test
    void solverFillsBoardCompletely() {
        Board board = new Board();
        assertTrue(new RandomSolver().solve(board));
        assertTrue(board.isSolved());
    }

    @Test
    void generatedPuzzleHasExactlyOneSolution() {
        Board puzzle = new PuzzleGenerator().generate(Difficulty.EASY);
        assertEquals(1, new SolutionCounter().countSolutions(puzzle, 2));
    }
}
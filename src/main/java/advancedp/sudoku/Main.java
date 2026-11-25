package advancedp.sudoku;

import advancedp.sudoku.model.Board;
import advancedp.sudoku.model.Difficulty;
import advancedp.sudoku.model.RandomSolver;
import advancedp.sudoku.model.Solver;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");

        Board board = new Board();
        Solver solver = new RandomSolver();
        solver.solve(board);
        board.removeCells(Difficulty.EASY.getCellsToRemove());
        board.print();}
}
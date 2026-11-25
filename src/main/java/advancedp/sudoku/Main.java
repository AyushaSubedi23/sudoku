package advancedp.sudoku;

import advancedp.sudoku.model.Board;
import advancedp.sudoku.model.Difficulty;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");

        Board board = new Board();
        board.solveRandom();
        board.removeCells(Difficulty.EASY.getCellsToRemove());
        board.print(); }
}
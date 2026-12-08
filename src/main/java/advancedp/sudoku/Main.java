package advancedp.sudoku;

import advancedp.sudoku.model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");


        Board board = new Board();
        new RandomSolver().solve(board);
        System.out.println(board.isSolved());   // full valid board
        board.setValue(0, 0, 0);
        System.out.println(board.isSolved());   // one empty cell
}
}
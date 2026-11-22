package advancedp.sudoku;

import advancedp.sudoku.model.Board;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");

        Board board = new Board();
        board.setValue(0, 0, 5);
        board.setValue(4, 4, 9);
        board.print();
    }
}
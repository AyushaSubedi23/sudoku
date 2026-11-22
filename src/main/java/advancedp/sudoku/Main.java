package advancedp.sudoku;

import advancedp.sudoku.model.Board;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");

        Board board = new Board();
        board.setValue(0, 0, 5);
        System.out.println(board.isValidPlacement(0, 5, 5)); // same row as the 5
        System.out.println(board.isValidPlacement(5, 0, 5)); // same column as the 5
        System.out.println(board.isValidPlacement(5, 5, 5)); // different row and column
    }
}
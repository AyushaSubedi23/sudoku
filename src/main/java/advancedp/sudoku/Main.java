package advancedp.sudoku;

import advancedp.sudoku.model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");

        Board puzzle = new PuzzleGenerator().generate(Difficulty.EASY);
        puzzle.print();
        Hint hint = puzzle.findHint();
        if (hint != null) {
            System.out.println(hint.getExplanation());
        }
}
}
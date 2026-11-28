package advancedp.sudoku;

import advancedp.sudoku.model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");
        Move m = new Move(2, 3, 0, 7);
        System.out.println(m.getRow() + "," + m.getCol() + ": " + m.getOldValue() + " -> " + m.getNewValue());

        Board puzzle = new PuzzleGenerator().generate(Difficulty.EASY);
        puzzle.print();
        System.out.println(new SolutionCounter().countSolutions(puzzle, 2));}
}
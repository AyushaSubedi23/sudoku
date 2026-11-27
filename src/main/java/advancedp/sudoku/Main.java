package advancedp.sudoku;

import advancedp.sudoku.model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");

        Board puzzle = new PuzzleGenerator().generate(Difficulty.EASY);
        puzzle.print();
        System.out.println(new SolutionCounter().countSolutions(puzzle, 2));}
}
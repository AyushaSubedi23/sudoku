package advancedp.sudoku;

import advancedp.sudoku.model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");



        Game game = new Game(new PuzzleGenerator().generate(Difficulty.EASY));
        game.getBoard().print();
        game.makeMove(0, 0, 5);
}
}
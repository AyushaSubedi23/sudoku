package advancedp.sudoku;

import advancedp.sudoku.model.Cell;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");

        Cell c = new Cell(0, false);
        c.setValue(5);
        System.out.println(c.getValue());

        Cell fixed = new Cell(3, true);
        fixed.setValue(7);
    }
}
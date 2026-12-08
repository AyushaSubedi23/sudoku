package advancedp.sudoku;
import advancedp.sudoku.data.SaveManager;
import advancedp.sudoku.model.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Let's make Sudoku");

        Board puzzle = new PuzzleGenerator().generate(Difficulty.EASY);
        SaveManager manager = new SaveManager("save.txt");
        try {
            manager.save(puzzle);
            Board loaded = manager.load();
            loaded.print();
        } catch (java.io.IOException e) {
            System.out.println("Could not read or write the save file: " + e.getMessage());
        }
}
}
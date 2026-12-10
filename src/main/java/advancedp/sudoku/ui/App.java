package advancedp.sudoku.ui;

import advancedp.sudoku.model.Board;
import advancedp.sudoku.model.Difficulty;
import advancedp.sudoku.model.PuzzleGenerator;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        Board puzzle = new PuzzleGenerator().generate(Difficulty.EASY);

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(2);
        grid.setVgap(2);

        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                int v = puzzle.getValue(r, c);
                Label cell = new Label(v == 0 ? "" : String.valueOf(v));
                cell.setMinSize(50, 50);
                cell.setAlignment(Pos.CENTER);
                cell.setStyle("-fx-border-color: gray; -fx-font-size: 20;");
                grid.add(cell, c, r);
            }
        }

        stage.setTitle("Sudoku");
        stage.setScene(new Scene(grid, 520, 520));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
package advancedp.sudoku.ui;

import advancedp.sudoku.model.Board;
import advancedp.sudoku.model.Difficulty;
import advancedp.sudoku.model.Game;
import advancedp.sudoku.model.Hint;
import advancedp.sudoku.model.PuzzleGenerator;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class App extends Application {
    private Game game;
    private final Label[][] cells = new Label[Board.SIZE][Board.SIZE];
    private final Label status = new Label("Click a cell, then type 1-9");
    private int selRow = -1;
    private int selCol = -1;

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(2);
        grid.setVgap(2);

        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                Label cell = new Label();
                cell.setMinSize(52, 52);
                cell.setAlignment(Pos.CENTER);
                final int row = r;
                final int col = c;
                cell.setOnMouseClicked(e -> select(row, col));
                GridPane.setMargin(cell, new Insets(r % 3 == 0 && r != 0 ? 5 : 0, 0, 0, c % 3 == 0 && c != 0 ? 5 : 0));
                cells[r][c] = cell;
                grid.add(cell, c, r);
            }
        }

        Button undo = new Button("Undo");
        Button redo = new Button("Redo");
        Button hint = new Button("Hint");
        Button newGame = new Button("New game");
        undo.setOnAction(e -> { game.undo(); refresh(); });
        redo.setOnAction(e -> { game.redo(); refresh(); });
        hint.setOnAction(e -> showHint());
        newGame.setOnAction(e -> startNewGame());
        for (Button b : new Button[] {undo, redo, hint, newGame}) {
            b.setFocusTraversable(false);
        }

        HBox buttons = new HBox(10, undo, redo, hint, newGame);
        buttons.setAlignment(Pos.CENTER);
        buttons.setPadding(new Insets(10));
        status.setPadding(new Insets(10));
        status.setStyle("-fx-font-size: 14;");

        BorderPane root = new BorderPane();
        root.setTop(status);
        BorderPane.setAlignment(status, Pos.CENTER);
        root.setCenter(grid);
        root.setBottom(buttons);

        Scene scene = new Scene(root, 600, 680);
        scene.setOnKeyPressed(e -> {
            String t = e.getText();
            if (t.matches("[1-9]")) {
                place(Integer.parseInt(t));
            } else if (t.equals("0") || e.getCode().toString().equals("BACK_SPACE")
                    || e.getCode().toString().equals("DELETE")) {
                place(0);
            }
        });

        startNewGame();
        stage.setTitle("Sudoku");
        stage.setScene(scene);
        stage.show();
    }

    private void startNewGame() {
        game = new Game(new PuzzleGenerator().generate(Difficulty.EASY));
        selRow = -1;
        selCol = -1;
        status.setText("Click a cell, then type 1-9");
        refresh();
    }

    private void select(int row, int col) {
        selRow = row;
        selCol = col;
        refresh();
    }

    private void place(int value) {
        if (selRow < 0) {
            status.setText("Select a cell first");
            return;
        }
        try {
            game.makeMove(selRow, selCol, value);
            Board board = game.getBoard();
            if (board.isSolved()) {
                status.setText("Solved! Nice work.");
            } else if (value != 0 && !board.isValidPlacement(selRow, selCol, value)) {
                status.setText("Careful: " + value + " already appears in its row, column or box");
            } else {
                status.setText("");
            }
        } catch (IllegalStateException ex) {
            status.setText("That cell is a clue and can't be changed");
        }
        refresh();
    }

    private void showHint() {
        Hint hint = game.requestHint();
        if (hint == null) {
            status.setText("No easy hint available right now");
            return;
        }
        selRow = hint.getRow();
        selCol = hint.getCol();
        status.setText(hint.getExplanation());
        refresh();
    }

    private void refresh() {
        Board board = game.getBoard();
        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                int v = board.getValue(r, c);
                Label cell = cells[r][c];
                cell.setText(v == 0 ? "" : String.valueOf(v));

                String bg = (r == selRow && c == selCol) ? "#ffe082" : "white";
                String color = board.isGiven(r, c) ? "black" : "#1565c0";
                String weight = board.isGiven(r, c) ? "bold" : "normal";
                if (v != 0 && !board.isGiven(r, c) && !board.isValidPlacement(r, c, v)) {
                    color = "#c62828";
                }
                cell.setStyle("-fx-background-color: " + bg + "; -fx-border-color: #9e9e9e;"
                        + "-fx-font-size: 22; -fx-text-fill: " + color + "; -fx-font-weight: " + weight + ";");
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
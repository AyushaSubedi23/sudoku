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
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class App extends Application {
    private Game game;
    private Difficulty difficulty = Difficulty.EASY;
    private Theme theme = Theme.LIGHT;
    private final Label[][] cells = new Label[Board.SIZE][Board.SIZE];
    private final Label status = new Label("Select a cell then enter a number");
    private final BorderPane root = new BorderPane();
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

        ComboBox<Difficulty> difficultyBox = new ComboBox<>();
        difficultyBox.getItems().addAll(Difficulty.values());
        difficultyBox.setValue(difficulty);
        difficultyBox.setOnAction(e -> {
            difficulty = difficultyBox.getValue();
            startNewGame();
        });

        ComboBox<Theme> themeBox = new ComboBox<>();
        themeBox.getItems().addAll(Theme.values());
        themeBox.setValue(theme);
        themeBox.setOnAction(e -> {
            theme = themeBox.getValue();
            applyTheme();
        });

        for (Button b : new Button[] {undo, redo, hint, newGame}) {
            b.setFocusTraversable(false);
        }
        difficultyBox.setFocusTraversable(false);
        themeBox.setFocusTraversable(false);

        HBox buttons = new HBox(10, undo, redo, hint, newGame, difficultyBox, themeBox);
        buttons.setAlignment(Pos.CENTER);
        buttons.setPadding(new Insets(10));
        status.setPadding(new Insets(10));

        root.setTop(status);
        BorderPane.setAlignment(status, Pos.CENTER);
        root.setCenter(grid);
        root.setBottom(buttons);

        Scene scene = new Scene(root, 700, 680);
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
        applyTheme();
        stage.setTitle("Sudoku");
        stage.setScene(scene);
        stage.show();
    }

    private void startNewGame() {
        game = new Game(new PuzzleGenerator().generate(difficulty));
        selRow = -1;
        selCol = -1;
        status.setText("Click a cell, then type 1-9");
        refresh();
    }

    private void applyTheme() {
        root.setStyle("-fx-background-color: " + theme.background + ";");
        status.setStyle("-fx-font-size: 14; -fx-text-fill: " + theme.text + ";");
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
                status.setText("Solved! Good job");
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
            status.setText("No more hint is available right now");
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

                String bg = (r == selRow && c == selCol) ? theme.selected : theme.cellBackground;
                String color = board.isGiven(r, c) ? theme.clue : theme.player;
                String weight = board.isGiven(r, c) ? "bold" : "normal";
                if (v != 0 && !board.isGiven(r, c) && !board.isValidPlacement(r, c, v)) {
                    color = theme.error;
                }
                cell.setStyle("-fx-background-color: " + bg + "; -fx-border-color: " + theme.border + ";"
                        + "-fx-font-size: 22; -fx-text-fill: " + color + "; -fx-font-weight: " + weight + ";");
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
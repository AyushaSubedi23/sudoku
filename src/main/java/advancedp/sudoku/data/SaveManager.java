package advancedp.sudoku.data;

import advancedp.sudoku.model.Board;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SaveManager {
    private final Path file;

    public SaveManager(String fileName) {
        this.file = Path.of(fileName);
    }

    public void save(Board board) throws IOException {
        Files.writeString(file, board.toSaveString());
    }

    public Board load() throws IOException {
        return Board.fromSaveString(Files.readString(file));
    }

    public boolean exists() {
        return Files.exists(file);
    }
}
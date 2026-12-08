package advancedp.sudoku.model;

import java.util.ArrayDeque;
import java.util.Deque;

public class Game {
    private final Board board;
    private final Deque<Move> undoStack = new ArrayDeque<>();
    private final Deque<Move> redoStack = new ArrayDeque<>();

    public Game(Board board) {
        this.board = board;
    }

    public void makeMove(int row, int col, int value) {
        int oldValue = board.getValue(row, col);
        board.setValue(row, col, value);
        undoStack.push(new Move(row, col, oldValue, value));
        redoStack.clear();
    }

    public boolean undo() {
        if (undoStack.isEmpty()) {
            return false;
        }
        Move move = undoStack.pop();
        board.setValue(move.getRow(), move.getCol(), move.getOldValue());
        redoStack.push(move);
        return true;
    }

    public boolean redo() {
        if (redoStack.isEmpty()) {
            return false;
        }
        Move move = redoStack.pop();
        board.setValue(move.getRow(), move.getCol(), move.getNewValue());
        undoStack.push(move);
        return true;
    }

    public Board getBoard() {
        return board;
    }
    public Hint requestHint() {
        return board.findHint();
    }
}
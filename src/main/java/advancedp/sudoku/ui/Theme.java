package advancedp.sudoku.ui;

public enum Theme {
    LIGHT("Light", "#f5f5f5", "white", "#ffe082", "#9e9e9e", "black", "#1565c0", "#c62828", "#212121"),
    DARK("Dark", "#1e1e2e", "#2a2a3c", "#5c6bc0", "#44475a", "#f8f8f2", "#8be9fd", "#ff5555", "#f8f8f2"),
    PASTEL("Pastel", "#fdf2f8", "#fffafc", "#fbcfe8", "#e9d5ff", "#6b21a8", "#db2777", "#dc2626", "#6b21a8"),
    NEON("Neon", "#0d0221", "#150634", "#ff00a0", "#3a0ca3", "#00f5d4", "#f15bb5", "#ff4d4d", "#00f5d4");

    public final String label;
    public final String background;
    public final String cellBackground;
    public final String selected;
    public final String border;
    public final String clue;
    public final String player;
    public final String error;
    public final String text;

    Theme(String label, String background, String cellBackground, String selected,
          String border, String clue, String player, String error, String text) {
        this.label = label;
        this.background = background;
        this.cellBackground = cellBackground;
        this.selected = selected;
        this.border = border;
        this.clue = clue;
        this.player = player;
        this.error = error;
        this.text = text;
    }

    @Override
    public String toString() {
        return label;
    }
}
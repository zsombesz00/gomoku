package hu.university.gomoku.model;

// Egy lépést reprezentál
public class Move {
    private final int row;
    private final int col;
    private final Player player;

    public Move(int row, int col, Player player) {
        this.row = row;
        this.col = col;
        this.player = player;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public Player getPlayer() { return player; }

    @Override
    public String toString() {
        return "Move{row=" + row + ", col=" + col + ", player=" + player + "}";
    }
}

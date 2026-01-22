package hu.university.gomoku.model;

// Egy mezőt reprezentál a táblán
public final class Cell {
    private final int row;
    private final int col;
    private final char value; // ' ', 'X', 'O'

    public Cell(int row, int col, char value) {
        this.row = row;
        this.col = col;
        this.value = value;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public char getValue() { return value; }

    @Override
    public String toString() {
        return "Cell{" + row + "," + col + "='" + value + "'}";
    }
}

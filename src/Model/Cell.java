package Model;

public class Cell {

    private final int row;
    private final int col;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isAt(int row, int col) {
        return this.row == row && this.col == col;
    }
}

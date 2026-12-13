package Model;

public class Fall {

    private final int col;
    private final int fromRow;
    private final int toRow;

    public Fall(int col, int fromRow, int toRow) {
        this.col = col;
        this.fromRow = fromRow;
        this.toRow = toRow;
    }

    public int getCol() {
        return col;
    }

    public int getFromRow() {
        return fromRow;
    }

    public int getToRow() {
        return toRow;
    }

    public int getDistance() {
        return toRow - fromRow;
    }
}

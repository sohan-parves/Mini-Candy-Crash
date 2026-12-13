package Logic;

import Config.GameConfig;
import Model.Cell;
import Model.Fall;

import java.util.List;

public class GameBoard {

    public final int[][] board = new int[GameConfig.SIZE][GameConfig.SIZE];

    private final BoardGenerator generator = new BoardGenerator();
    private final MatchFinder matchFinder = new MatchFinder();
    private final GravityHandler gravityHandler = new GravityHandler();
    private final BlockSpawner blockSpawner = new BlockSpawner();
    private final ScoreKeeper scoreKeeper = new ScoreKeeper();

    public GameBoard() {
        generateBoard();
    }

    public void generateBoard() {
        scoreKeeper.reset();
        generator.fill(board);
    }

    public int getScore() {
        return scoreKeeper.get();
    }

    public boolean isAdjacent(int r1, int c1, int r2, int c2) {
        return Math.abs(r1 - r2) + Math.abs(c1 - c2) == 1;
    }

    public void swapBlocks(int r1, int c1, int r2, int c2) {
        int temp = board[r1][c1];
        board[r1][c1] = board[r2][c2];
        board[r2][c2] = temp;
    }

    public boolean isValidSwap(int r1, int c1, int r2, int c2) {
        if (!isAdjacent(r1, c1, r2, c2)) {
            return false;
        }
        swapBlocks(r1, c1, r2, c2);
        boolean valid = matchFinder.hasMatches(board);
        swapBlocks(r1, c1, r2, c2);
        return valid;
    }

    public List<Cell> findMatches() {
        return matchFinder.findCells(board);
    }

    public void removeCells(List<Cell> cells) {
        for (Cell cell : cells) {
            board[cell.getRow()][cell.getCol()] = GameConfig.EMPTY;
        }
        scoreKeeper.add(cells.size() * GameConfig.SCORE_PER_BLOCK);
    }

    public List<Fall> applyGravity() {
        return gravityHandler.apply(board);
    }

    public int[] refill() {
        return blockSpawner.refill(board);
    }
}

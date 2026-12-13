package Logic;

import Config.GameConfig;
import Model.Cell;

import java.util.ArrayList;
import java.util.List;

public class MatchFinder {

    public List<Cell> findCells(int[][] grid) {
        int size = GameConfig.SIZE;
        boolean[][] marked = new boolean[size][size];

        markRows(grid, marked);
        markColumns(grid, marked);

        List<Cell> cells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (marked[row][col]) {
                    cells.add(new Cell(row, col));
                }
            }
        }
        return cells;
    }

    public boolean hasMatches(int[][] grid) {
        return !findCells(grid).isEmpty();
    }

    private void markRows(int[][] grid, boolean[][] marked) {
        int size = GameConfig.SIZE;

        for (int row = 0; row < size; row++) {
            int col = 0;
            while (col < size) {
                int start = col;
                while (col < size && grid[row][col] == grid[row][start]) {
                    col++;
                }
                if (grid[row][start] != GameConfig.EMPTY
                        && col - start >= GameConfig.MIN_MATCH) {
                    for (int k = start; k < col; k++) {
                        marked[row][k] = true;
                    }
                }
            }
        }
    }

    private void markColumns(int[][] grid, boolean[][] marked) {
        int size = GameConfig.SIZE;

        for (int col = 0; col < size; col++) {
            int row = 0;
            while (row < size) {
                int start = row;
                while (row < size && grid[row][col] == grid[start][col]) {
                    row++;
                }
                if (grid[start][col] != GameConfig.EMPTY
                        && row - start >= GameConfig.MIN_MATCH) {
                    for (int k = start; k < row; k++) {
                        marked[k][col] = true;
                    }
                }
            }
        }
    }
}

package Logic;

import Config.GameConfig;

import java.util.Random;

public class BoardGenerator {

    private final Random random = new Random();

    public void fill(int[][] grid) {
        for (int row = 0; row < GameConfig.SIZE; row++) {
            for (int col = 0; col < GameConfig.SIZE; col++) {
                int color;
                do {
                    color = random.nextInt(GameConfig.COLOR_COUNT);
                } while (createsMatch(grid, row, col, color));
                grid[row][col] = color;
            }
        }
    }

    private boolean createsMatch(int[][] grid, int row, int col, int color) {
        boolean horizontal = col >= 2
                && grid[row][col - 1] == color
                && grid[row][col - 2] == color;
        boolean vertical = row >= 2
                && grid[row - 1][col] == color
                && grid[row - 2][col] == color;
        return horizontal || vertical;
    }
}

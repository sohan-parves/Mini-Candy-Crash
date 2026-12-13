package Logic;

import Config.GameConfig;

import java.util.Random;

public class BlockSpawner {

    private final Random random = new Random();

    public int[] refill(int[][] grid) {
        int[] counts = new int[GameConfig.SIZE];

        for (int col = 0; col < GameConfig.SIZE; col++) {
            for (int row = 0; row < GameConfig.SIZE; row++) {
                if (grid[row][col] == GameConfig.EMPTY) {
                    grid[row][col] = random.nextInt(GameConfig.COLOR_COUNT);
                    counts[col]++;
                }
            }
        }
        return counts;
    }
}

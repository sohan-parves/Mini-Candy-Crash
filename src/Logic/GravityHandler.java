package Logic;

import Config.GameConfig;
import Model.Fall;

import java.util.ArrayList;
import java.util.List;

public class GravityHandler {

    public List<Fall> apply(int[][] grid) {
        List<Fall> falls = new ArrayList<>();

        for (int col = 0; col < GameConfig.SIZE; col++) {
            int writeRow = GameConfig.SIZE - 1;

            for (int row = GameConfig.SIZE - 1; row >= 0; row--) {
                if (grid[row][col] != GameConfig.EMPTY) {
                    if (writeRow != row) {
                        grid[writeRow][col] = grid[row][col];
                        falls.add(new Fall(col, row, writeRow));
                    }
                    writeRow--;
                }
            }

            while (writeRow >= 0) {
                grid[writeRow][col] = GameConfig.EMPTY;
                writeRow--;
            }
        }
        return falls;
    }
}

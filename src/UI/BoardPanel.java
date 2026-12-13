package UI;

import Config.GameConfig;

import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.Rectangle;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class BoardPanel extends JPanel {

    private final JButton[][] buttons =
            new JButton[GameConfig.SIZE][GameConfig.SIZE];

    private CellClickListener clickListener;
    private boolean animating = false;

    public BoardPanel() {
        setLayout(null);
        setOpaque(true);
        setBackground(Theme.BOARD_BACKGROUND);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (!animating) {
                    layoutCells();
                }
            }
        });

        createButtons();
    }

    private void createButtons() {
        for (int row = 0; row < GameConfig.SIZE; row++) {
            for (int col = 0; col < GameConfig.SIZE; col++) {

                JButton button = new JButton();
                button.setOpaque(true);
                button.setContentAreaFilled(true);
                button.setFocusPainted(false);
                button.setBorder(Theme.NORMAL_BORDER);

                int r = row;
                int c = col;
                button.addActionListener(e -> {
                    if (clickListener != null) {
                        clickListener.onCellClicked(r, c);
                    }
                });

                buttons[row][col] = button;
                add(button);
            }
        }
    }

    public void setCellClickListener(CellClickListener clickListener) {
        this.clickListener = clickListener;
    }

    public boolean isAnimating() {
        return animating;
    }

    public void setAnimating(boolean animating) {
        this.animating = animating;
    }

    public JButton getButton(int row, int col) {
        return buttons[row][col];
    }

    public Rectangle cellRect(int row, int col) {
        int w = getWidth();
        int h = getHeight();
        int n = GameConfig.SIZE;

        int x = col * w / n;
        int y = row * h / n;
        int nextX = (col + 1) * w / n;
        int nextY = (row + 1) * h / n;
        return new Rectangle(x, y, nextX - x, nextY - y);
    }

    public void layoutCells() {
        for (int row = 0; row < GameConfig.SIZE; row++) {
            for (int col = 0; col < GameConfig.SIZE; col++) {
                buttons[row][col].setBounds(cellRect(row, col));
            }
        }
    }

    public void showGrid(int[][] grid) {
        for (int row = 0; row < GameConfig.SIZE; row++) {
            for (int col = 0; col < GameConfig.SIZE; col++) {
                int value = grid[row][col];
                if (value == GameConfig.EMPTY) {
                    buttons[row][col].setVisible(false);
                } else {
                    buttons[row][col].setBackground(Theme.COLORS[value]);
                    buttons[row][col].setVisible(true);
                }
            }
        }
    }

    public void snap(int[][] grid) {
        layoutCells();
        showGrid(grid);
    }

    public void setSelected(int row, int col, boolean selected) {
        buttons[row][col].setBorder(
                selected ? Theme.SELECTED_BORDER : Theme.NORMAL_BORDER
        );
    }
}

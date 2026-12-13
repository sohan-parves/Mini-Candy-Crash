package Animation;

import javax.swing.JButton;
import java.awt.Rectangle;

public class ClearTarget {

    private final JButton button;
    private final Rectangle cell;

    public ClearTarget(JButton button, Rectangle cell) {
        this.button = button;
        this.cell = cell;
    }

    public void shrink(double progress) {
        int w = (int) Math.round(cell.width * (1 - progress));
        int h = (int) Math.round(cell.height * (1 - progress));
        button.setBounds(
                cell.x + (cell.width - w) / 2,
                cell.y + (cell.height - h) / 2,
                w,
                h
        );
    }
}

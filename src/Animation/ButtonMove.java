package Animation;

import javax.swing.JButton;

public class ButtonMove {

    private final JButton button;
    private final int x0;
    private final int y0;
    private final int x1;
    private final int y1;

    public ButtonMove(JButton button, int x0, int y0, int x1, int y1) {
        this.button = button;
        this.x0 = x0;
        this.y0 = y0;
        this.x1 = x1;
        this.y1 = y1;
    }

    public JButton getButton() {
        return button;
    }

    public void moveToStart() {
        button.setLocation(x0, y0);
    }

    public void applyProgress(double t) {
        button.setLocation(lerp(x0, x1, t), lerp(y0, y1, t));
    }

    private int lerp(int from, int to, double t) {
        return (int) Math.round(from + (to - from) * t);
    }
}

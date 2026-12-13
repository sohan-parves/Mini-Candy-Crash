package Animation;

import javax.swing.JPanel;
import java.util.List;
import java.util.function.DoubleUnaryOperator;

public final class SlideAnimation {

    private SlideAnimation() {
    }

    public static void play(JPanel panel, List<ButtonMove> moves, int frames,
                            DoubleUnaryOperator easing, Runnable done) {

        if (moves.isEmpty()) {
            done.run();
            return;
        }

        for (ButtonMove move : moves) {
            panel.setComponentZOrder(move.getButton(), 0);
            move.moveToStart();
        }

        AnimationRunner.run(frames, p -> {
            double t = easing.applyAsDouble(p);
            for (ButtonMove move : moves) {
                move.applyProgress(t);
            }
        }, done);
    }
}

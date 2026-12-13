package Animation;

import Config.GameConfig;

import javax.swing.Timer;
import java.util.function.DoubleConsumer;

public final class AnimationRunner {

    private AnimationRunner() {
    }

    public static void run(int frames, DoubleConsumer step, Runnable done) {
        int[] frame = {0};

        Timer timer = new Timer(GameConfig.FRAME_DELAY, null);
        timer.addActionListener(e -> {
            frame[0]++;
            step.accept((double) frame[0] / frames);

            if (frame[0] >= frames) {
                timer.stop();
                done.run();
            }
        });
        timer.start();
    }
}

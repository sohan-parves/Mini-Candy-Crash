package Animation;

import java.util.List;

public final class ClearAnimation {

    private ClearAnimation() {
    }

    public static void play(List<ClearTarget> targets, int frames, Runnable done) {
        AnimationRunner.run(frames, p -> {
            for (ClearTarget target : targets) {
                target.shrink(p);
            }
        }, done);
    }
}

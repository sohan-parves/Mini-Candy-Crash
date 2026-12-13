package Animation;

import java.util.function.DoubleUnaryOperator;

public final class Easing {

    public static final DoubleUnaryOperator SMOOTH = t -> t * t * (3 - 2 * t);
    public static final DoubleUnaryOperator FALL = t -> t * t;

    private Easing() {
    }
}

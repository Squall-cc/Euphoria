package cc.squall.euphoria.utils.render.animation;
import java.util.function.DoubleUnaryOperator;

import static java.lang.Math.PI;
import static java.lang.Math.cos;
import static java.lang.Math.pow;
import static java.lang.Math.sin;
import static java.lang.Math.sqrt;


// this is not skidded.
// this is a faithful port of every animation.
// animations from:
// cobalt (skidded from juul, tenacity, and pandaware)
// atlas (lunozol, w for convincing me old system from cobalt was dogshit)
public enum Easing {
    LINEAR(x -> x),

    QUAD_IN(x -> x * x),
    QUAD_OUT(x -> 1 - pow(1 - x, 2)),
    QUAD_IN_OUT(x -> inOut(x, t -> t * t)),

    CUBIC_IN(x -> x * x * x),
    CUBIC_OUT(x -> 1 - pow(1 - x, 3)),
    CUBIC_IN_OUT(x -> inOut(x, t -> t * t * t)),

    QUART_IN(x -> pow(x, 4)),
    QUART_OUT(x -> 1 - pow(1 - x, 4)),
    QUART_IN_OUT(x -> inOut(x, t -> pow(t, 4))),

    QUINT_IN(x -> pow(x, 5)),
    QUINT_OUT(x -> 1 - pow(1 - x, 5)),
    QUINT_IN_OUT(x -> inOut(x, t -> pow(t, 5))),

    SINE_IN(x -> 1 - cos(x * PI / 2)),
    SINE_OUT(x -> sin(x * PI / 2)),
    SINE_IN_OUT(x -> (1 - cos(x * PI)) / 2),

    EXPO_IN(x -> x == 0 ? 0 : pow(2, 10 * x - 10)),
    EXPO_OUT(x -> x == 1 ? 1 : 1 - pow(2, -10 * x)),
    EXPO_IN_OUT(x -> x == 0 || x == 1 ? x : inOut(x, t -> pow(2, 10 * t - 10))),

    CIRC_IN(x -> 1 - sqrt(1 - x * x)),
    CIRC_OUT(x -> sqrt(1 - pow(x - 1, 2))),
    CIRC_IN_OUT(x -> inOut(x, t -> 1 - sqrt(1 - t * t))),

    BACK_IN(Easing::backIn),
    BACK_OUT(x -> 1 - backIn(1 - x)),
    BACK_IN_OUT(x -> inOut(x, Easing::backIn)),

    ELASTIC_IN(x -> 1 - elasticOut(1 - x)),
    ELASTIC_OUT(Easing::elasticOut),
    ELASTIC_IN_OUT(x -> inOut(x, t -> 1 - elasticOut(1 - t))),

    BOUNCE_IN(x -> 1 - bounceOut(1 - x)),
    BOUNCE_OUT(Easing::bounceOut),
    BOUNCE_IN_OUT(x -> inOut(x, t -> 1 - bounceOut(1 - t))),

    SMOOTH_STEP(x -> x * x * (3 - 2 * x)),
    SIGMOID(x -> (logistic(12 * x - 6) - logistic(-6)) / (logistic(6) - logistic(-6)));

    private final DoubleUnaryOperator curve;

    Easing(DoubleUnaryOperator curve) {
        this.curve = curve;
    }

    public double apply(double progress) {
        return curve.applyAsDouble(Math.clamp(progress, 0, 1));
    }

    // in curve first half, mirrored after
    private static double inOut(double x, DoubleUnaryOperator in) {
        return x < 0.5 ? in.applyAsDouble(2 * x) / 2 : 1 - in.applyAsDouble(2 - 2 * x) / 2;
    }

    private static double backIn(double x) {
        return 2.70158 * x * x * x - 1.70158 * x * x;
    }

    private static double elasticOut(double x) {
        return x == 0 || x == 1 ? x : pow(2, -10 * x) * sin((x * 10 - 0.75) * (2 * PI / 3)) + 1;
    }

    private static double bounceOut(double x) {
        double n = 7.5625, d = 2.75;

        if (x < 1 / d) return n * x * x;
        if (x < 2 / d) return n * (x -= 1.5 / d) * x + 0.75;
        if (x < 2.5 / d) return n * (x -= 2.25 / d) * x + 0.9375;
        return n * (x -= 2.625 / d) * x + 0.984375;
    }

    private static double logistic(double x) {
        return 1 / (1 + Math.exp(-x));
    }
}
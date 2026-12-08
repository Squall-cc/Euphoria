package cc.squall.euphoria.utils.render.animation;

public final class Animation {

    private final Easing easing;
    private final long duration;

    private double from;
    private double to;
    private long start;

    public Animation(Easing easing, long ms) {
        this(easing, ms, 0);
    }

    public Animation(Easing easing, long ms, double startValue) {
        this.easing = easing;
        this.duration = ms;
        set(startValue);
    }

    public float get(double target) {
        if (target != to) {
            from = value();
            to = target;
            start = System.nanoTime();
        }

        return (float) value();
    }

    public float get(boolean on) {
        return get(on ? 1 : 0);
    }

    public void set(double value) {
        from = value;
        to = value;
        start = System.nanoTime();
    }

    public boolean isDone() {
        return progress() >= 1;
    }

    private double progress() {
        return duration <= 0 ? 1 : Math.min(1, (System.nanoTime() - start) / (duration * 1_000_000.0));
    }

    private double value() {
        double progress = progress();
        return progress >= 1 ? to : from + (to - from) * easing.apply(progress);
    }
}
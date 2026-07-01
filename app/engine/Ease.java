package app.engine;

public final class Ease {

    public static double clamp01(double t) {
        return t < 0 ? 0 : t > 1 ? 1 : t;
    }

    public static double out(double t) {
        t = clamp01(t);
        return 1 - Math.pow(1 - t, 3);
    }

    public static double inOut(double t) {
        t = clamp01(t);
        return t < 0.5 ? 4 * t * t * t : 1 - Math.pow(-2 * t + 2, 3) / 2;
    }

    public static double appear(double localT, double start, double dur) {
        return out((localT - start) / dur);
    }
}

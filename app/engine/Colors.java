package app.engine;

import java.awt.Color;

public final class Colors {

    public static Color hex(String h) {
        String s = h.startsWith("#") ? h.substring(1) : h;
        int r = Integer.parseInt(s.substring(0, 2), 16);
        int g = Integer.parseInt(s.substring(2, 4), 16);
        int b = Integer.parseInt(s.substring(4, 6), 16);
        return new Color(r, g, b);
    }

    public static Color alpha(Color c, double a) {
        int aa = (int) Math.round(clamp01(a) * 255);
        return new Color(c.getRed(), c.getGreen(), c.getBlue(), aa);
    }

    public static double clamp01(double t) {
        return t < 0 ? 0 : t > 1 ? 1 : t;
    }
}

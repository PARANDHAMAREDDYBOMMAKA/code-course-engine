package app.engine;

import java.util.ArrayList;
import java.util.List;

public final class Composition {
    public final int width;
    public final int height;
    public final int fps;
    public final List<TimedScene> scenes = new ArrayList<>();
    public final List<Overlay> overlays = new ArrayList<>();

    public Composition(int width, int height, int fps) {
        this.width = width;
        this.height = height;
        this.fps = fps;
    }

    public double duration() {
        return scenes.isEmpty() ? 0 : scenes.get(scenes.size() - 1).end;
    }

    public int totalFrames() {
        return Math.max(1, (int) Math.round(duration() * fps));
    }

    public TimedScene sceneAt(double t) {
        TimedScene result = null;
        for (TimedScene s : scenes) {
            if (s.start <= t) {
                result = s;
            } else {
                break;
            }
        }
        return result;
    }
}

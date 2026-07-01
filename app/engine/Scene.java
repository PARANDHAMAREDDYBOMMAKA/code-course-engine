package app.engine;

import java.awt.Graphics2D;

public interface Scene {
    void draw(Graphics2D g, double localT, double dur, int w, int h);
}

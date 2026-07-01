package app.engine;

import java.awt.Graphics2D;

public interface Overlay {
    void draw(Graphics2D g, double t, Composition comp);
}

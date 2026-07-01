package app.engine;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.MultipleGradientPaint;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

public final class Renderer {

    public static String render(Composition comp, String outPath, String audioPath) throws Exception {
        int w = comp.width, h = comp.height, fps = comp.fps;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_3BYTE_BGR);
        Graphics2D g = img.createGraphics();
        hints(g);
        byte[] data = ((DataBufferByte) img.getRaster().getDataBuffer()).getData();

        Encoder enc = new Encoder(w, h, fps, outPath, audioPath);
        int total = comp.totalFrames();
        for (int frame = 0; frame < total; frame++) {
            double t = (double) frame / fps;
            drawBackground(g, w, h);
            TimedScene sc = comp.sceneAt(t);
            if (sc != null) {
                sc.scene.draw(g, t - sc.start, sc.end - sc.start, w, h);
            }
            for (Overlay ov : comp.overlays) {
                ov.draw(g, t, comp);
            }
            enc.write(data);
            if (frame % fps == 0 || frame == total - 1) {
                System.out.print("\r  rendering " + String.format("%.1f", t) + "s / "
                        + String.format("%.1f", comp.duration()) + "s  (" + (frame + 1) + "/" + total + ")");
            }
        }
        enc.finish();
        System.out.println();
        return outPath;
    }

    private static void hints(Graphics2D g) {
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
    }

    private static void drawBackground(Graphics2D g, int w, int h) {
        g.setPaint(new GradientPaint(0, 0, Theme.BG_TOP, w * 0.4f, h, Theme.BG_BOTTOM));
        g.fillRect(0, 0, w, h);

        g.setColor(new Color(255, 255, 255, 6));
        int step = 90;
        for (int x = 0; x <= w; x += step) {
            g.drawLine(x, 0, x, h);
        }
        for (int y = 0; y <= h; y += step) {
            g.drawLine(0, y, w, y);
        }

        RadialGradientPaint glow = new RadialGradientPaint(
                new Point2D.Float(w * 0.5f, h * 0.32f),
                w * 0.75f,
                new float[]{0f, 1f},
                new Color[]{new Color(88, 166, 255, 28), new Color(88, 166, 255, 0)},
                MultipleGradientPaint.CycleMethod.NO_CYCLE);
        g.setPaint(glow);
        g.fillRect(0, 0, w, h);
    }
}

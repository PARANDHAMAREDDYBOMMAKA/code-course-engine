package app.engine;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.util.ArrayList;
import java.util.List;

public final class Overlays {

    public static Overlay captions() {
        return (g, t, comp) -> {
            TimedScene sc = comp.sceneAt(t);
            if (sc == null || sc.hideCaptions || sc.say == null || sc.say.isEmpty() || t >= sc.sayEnd) {
                return;
            }
            drawBlock(g, sc, t, comp.width, comp.height);
        };
    }

    private static void drawBlock(Graphics2D g, TimedScene sc, double t, int w, int h) {
        String[] words = sc.say.trim().split("\\s+");
        double span = Math.max(0.001, sc.sayEnd - sc.start);
        double per = span / words.length;
        int active = (int) Math.floor((t - sc.start) / per);
        if (active < 0) {
            active = 0;
        }
        if (active >= words.length) {
            active = words.length - 1;
        }

        int fontSize = (int) Math.max(34, Math.min(56, h * 0.045));
        Font f = new Font(Theme.FONT_UI, Font.BOLD, fontSize);
        g.setFont(f);
        FontRenderContext frc = g.getFontRenderContext();
        FontMetrics fm = g.getFontMetrics();
        int maxW = (int) (w * 0.7);
        int spaceW = fm.stringWidth(" ");

        List<List<Integer>> lines = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        int curW = 0;
        for (int i = 0; i < words.length; i++) {
            int ww = fm.stringWidth(words[i]);
            if (!cur.isEmpty() && curW + spaceW + ww > maxW) {
                lines.add(cur);
                cur = new ArrayList<>();
                curW = 0;
            }
            curW += (cur.isEmpty() ? 0 : spaceW) + ww;
            cur.add(i);
        }
        if (!cur.isEmpty()) {
            lines.add(cur);
        }

        int lineHeight = (int) (fontSize * 1.3);
        double blockTop = h * 0.82;
        for (int li = 0; li < lines.size(); li++) {
            List<Integer> line = lines.get(li);
            int lineW = 0;
            for (int k = 0; k < line.size(); k++) {
                lineW += fm.stringWidth(words[line.get(k)]);
                if (k > 0) {
                    lineW += spaceW;
                }
            }
            int x = (w - lineW) / 2;
            int baseY = (int) (blockTop + li * lineHeight + fm.getAscent());
            for (int idx : line) {
                String word = words[idx];
                Color fill = idx == active ? Theme.CAPTION_ACTIVE : Color.WHITE;
                outlineWord(g, f, frc, word, x, baseY, fill);
                x += fm.stringWidth(word) + spaceW;
            }
        }
    }

    private static void outlineWord(Graphics2D g, Font f, FontRenderContext frc, String word, int x, int baseY, Color fill) {
        GlyphVector gv = f.createGlyphVector(frc, word);
        Shape sh = gv.getOutline(x, baseY);
        g.setStroke(new BasicStroke(f.getSize() * 0.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.setColor(Theme.STROKE);
        g.draw(sh);
        g.setColor(fill);
        g.fill(sh);
    }

    public static Overlay progress() {
        return (g, t, comp) -> {
            double p = comp.duration() > 0 ? t / comp.duration() : 0;
            int barH = 8;
            int y = comp.height - barH;
            g.setColor(new Color(255, 255, 255, 30));
            g.fillRect(0, y, comp.width, barH);
            g.setColor(Theme.ACCENT);
            g.fillRect(0, y, (int) (comp.width * p), barH);
        };
    }

    public static Overlay brand(String handle) {
        return (g, t, comp) -> {
            if (handle == null) {
                return;
            }
            g.setFont(new Font(Theme.FONT_UI, Font.BOLD, 32));
            FontMetrics fm = g.getFontMetrics();
            int pad = 48;
            int y = 100;
            int tw = fm.stringWidth(handle);
            int x = comp.width - pad - tw;
            g.setColor(Theme.ACCENT);
            g.fillOval(x - 28, y - 22, 14, 14);
            g.setColor(Colors.alpha(Theme.TEXT, 0.85));
            g.drawString(handle, x, y);
        };
    }
}

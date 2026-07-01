package app.engine;

import app.content.Lang;
import app.content.Show;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.util.List;

public final class SceneFactory {

    public static Scene build(Show show, Lang defaultLang) {
        final Lang lang = show.codeLang != null ? show.codeLang : defaultLang;
        return (g, lt, dur, w, h) -> {
            if (show.bigText != null) {
                drawBig(g, show, lt, w, h);
                return;
            }
            double contentTop = show.heading != null ? 250 : 180;
            if (show.heading != null) {
                drawHeading(g, show.heading, lt, w, 96);
            }
            double centerY = (contentTop + (h - 170)) / 2;
            if (show.term != null) {
                drawDefinition(g, show, lt, w, centerY);
            } else if (show.bullets.length > 0) {
                drawBullets(g, show, lt, w, centerY);
            } else if (show.code != null) {
                drawCodeBlock(g, show, lang, lt, w, centerY);
            }
        };
    }

    private static double clamp(double v, double lo, double hi) {
        return v < lo ? lo : v > hi ? hi : v;
    }

    private static Font ui(int size) {
        return new Font(Theme.FONT_UI, Font.BOLD, size);
    }

    private static Font uiPlain(int size) {
        return new Font(Theme.FONT_UI, Font.PLAIN, size);
    }

    private static Font mono(int size) {
        return new Font(Theme.FONT_CODE, Font.PLAIN, size);
    }

    private static void drawHeading(Graphics2D g, String text, double lt, int w, double yTop) {
        double a = Ease.appear(lt, 0, 0.35);
        if (a <= 0) {
            return;
        }
        AffineTransform old = g.getTransform();
        g.translate(0, (1 - a) * -16);
        g.setFont(ui(52));
        FontMetrics fm = g.getFontMetrics();
        String up = text.toUpperCase();
        int tw = fm.stringWidth(up);
        int cx = w / 2;
        int baseY = (int) (yTop + 56);
        g.setColor(Colors.alpha(Theme.ACCENT, a));
        g.fillOval(cx - tw / 2 - 40, baseY - 38, 18, 18);
        g.setColor(Colors.alpha(Theme.TEXT, a));
        g.drawString(up, cx - tw / 2, baseY);
        int uw = (int) (tw * Ease.appear(lt, 0.15, 0.4));
        g.setColor(Colors.alpha(Theme.ACCENT, a));
        g.fillRoundRect(cx - tw / 2, baseY + 20, uw, 6, 3, 3);
        g.setTransform(old);
    }

    private static void drawBig(Graphics2D g, Show show, double lt, int w, int h) {
        double cy = h * 0.46;
        String[] lines = show.bigText.split("\n", -1);
        g.setFont(ui(112));
        FontMetrics fm = g.getFontMetrics();
        int lineH = 128;
        double totalH = lines.length * lineH;

        if (show.kicker != null) {
            double ka = Ease.appear(lt, 0, 0.4);
            if (ka > 0) {
                g.setFont(ui(38));
                FontMetrics km = g.getFontMetrics();
                String up = show.kicker.toUpperCase();
                int kw = km.stringWidth(up);
                g.setColor(Colors.alpha(Theme.ACCENT, ka));
                g.drawString(up, (w - kw) / 2, (int) (cy - totalH / 2 - 70));
            }
            g.setFont(ui(112));
        }

        for (int i = 0; i < lines.length; i++) {
            double la = Ease.appear(lt, 0.1 + i * 0.12, 0.5);
            if (la <= 0) {
                continue;
            }
            int tw = fm.stringWidth(lines[i]);
            int baseY = (int) (cy - totalH / 2 + i * lineH + fm.getAscent() + (1 - la) * 30);
            g.setColor(new Color(0, 0, 0, (int) (140 * la)));
            g.drawString(lines[i], (w - tw) / 2 + 3, baseY + 4);
            g.setColor(Colors.alpha(Theme.TEXT, la));
            g.drawString(lines[i], (w - tw) / 2, baseY);
        }

        double ua = Ease.appear(lt, 0.35, 0.4);
        int uw = (int) (190 * ua);
        g.setColor(Colors.alpha(Theme.ACCENT, ua));
        g.fillRoundRect(w / 2 - uw / 2, (int) (cy + totalH / 2 + 36), uw, 8, 4, 4);

        if (show.subtitle != null) {
            double sa = Ease.appear(lt, 0.5, 0.5);
            if (sa > 0) {
                g.setFont(uiPlain(48));
                FontMetrics sfm = g.getFontMetrics();
                int sw = sfm.stringWidth(show.subtitle);
                g.setColor(Colors.alpha(Theme.DIM, sa));
                g.drawString(show.subtitle, (w - sw) / 2, (int) (cy + totalH / 2 + 130));
            }
        }
    }

    private static void drawDefinition(Graphics2D g, Show show, double lt, int w, double centerY) {
        double a = Ease.appear(lt, 0, 0.4);
        if (a <= 0) {
            return;
        }
        g.setFont(uiPlain(46));
        List<String> defL = TextUtil.wrap(g, show.definition, (int) (w * 0.58));
        g.setFont(ui(88));
        FontMetrics tfm = g.getFontMetrics();
        int termW = tfm.stringWidth(show.term);
        g.setFont(uiPlain(46));
        FontMetrics dfm = g.getFontMetrics();
        int defW = 0;
        for (String l : defL) {
            defW = Math.max(defW, dfm.stringWidth(l));
        }

        int kickerH = show.kicker != null ? 56 : 0;
        int termH = 100;
        int defH = defL.size() * 62;
        int totalH = kickerH + termH + 28 + defH;
        double startY = centerY - totalH / 2.0;

        int panelW = Math.max(termW, defW) + 140;
        int panelX = (w - panelW) / 2;
        int panelY = (int) (startY - 60);
        int panelH = totalH + 120;

        AffineTransform old = g.getTransform();
        g.translate(0, (1 - a) * 24);
        Composite oc = g.getComposite();
        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) a));
        g.setColor(Theme.PANEL);
        g.fillRoundRect(panelX, panelY, panelW, panelH, 28, 28);
        g.setColor(Theme.BORDER);
        g.setStroke(new BasicStroke(2f));
        g.drawRoundRect(panelX, panelY, panelW, panelH, 28, 28);
        g.setColor(Theme.ACCENT);
        g.fillRoundRect(panelX, panelY, 8, panelH, 4, 4);

        double y = startY;
        if (show.kicker != null) {
            g.setFont(ui(30));
            FontMetrics km = g.getFontMetrics();
            String up = show.kicker.toUpperCase();
            g.setColor(Theme.ACCENT);
            g.drawString(up, (w - km.stringWidth(up)) / 2, (int) (y + 34));
            y += kickerH;
        }
        g.setFont(ui(88));
        g.setColor(Theme.ACCENT2);
        g.drawString(show.term, (w - termW) / 2, (int) (y + 82));
        y += termH + 28;
        g.setFont(uiPlain(46));
        g.setColor(Theme.TEXT);
        for (int i = 0; i < defL.size(); i++) {
            String l = defL.get(i);
            g.drawString(l, (w - dfm.stringWidth(l)) / 2, (int) (y + dfm.getAscent() + i * 62));
        }
        g.setComposite(oc);
        g.setTransform(old);
    }

    private static void drawBullets(Graphics2D g, Show show, double lt, int w, double centerY) {
        String[] bs = show.bullets;
        int reveal = show.reveal < 0 ? bs.length : Math.min(show.reveal, bs.length);
        g.setFont(uiPlain(54));
        FontMetrics fm = g.getFontMetrics();
        int marker = 26;
        int gap = 40;
        int rowH = 108;

        int maxW = 0;
        for (int i = 0; i < reveal; i++) {
            maxW = Math.max(maxW, marker + gap + fm.stringWidth(bs[i]));
        }
        double blockH = reveal * rowH;
        double startY = centerY - blockH / 2;
        int x = (w - maxW) / 2;

        for (int i = 0; i < reveal; i++) {
            boolean isNew = i == reveal - 1;
            double a = isNew ? Ease.appear(lt, 0.12, 0.4) : 1.0;
            if (a <= 0) {
                continue;
            }
            double dx = (1 - a) * 34;
            double rowTop = startY + i * rowH;
            int baseY = (int) (rowTop + fm.getAscent() + (rowH - fm.getAscent()) / 2 - 6);
            g.setColor(Colors.alpha(isNew ? Theme.ACCENT2 : Theme.ACCENT, a));
            g.fillRoundRect((int) (x + dx), (int) (rowTop + rowH / 2 - marker / 2), marker, marker, 7, 7);
            g.setColor(Colors.alpha(isNew ? Color.WHITE : Colors.hex("#c2cad4"), a));
            g.drawString(bs[i], (int) (x + dx + marker + gap), baseY);
        }
    }

    private static void drawCodeBlock(Graphics2D g, Show show, Lang lang, double lt, int w, double centerY) {
        String[] lines = show.code.split("\n", -1);
        int fontSize = 46;
        g.setFont(mono(fontSize));
        FontMetrics fm = g.getFontMetrics();
        int lineH = 62;
        int barH = 66;
        int padX = 48, padTop = 34, padBot = 32;

        int longest = 0;
        for (String l : lines) {
            longest = Math.max(longest, fm.stringWidth(l));
        }
        double cardW = clamp(longest + 2 * padX, w * 0.34, w * 0.82);
        double cardX = (w - cardW) / 2;
        double codeH = barH + padTop + lines.length * lineH + padBot;

        String[] outLines = show.output != null ? show.output.split("\n", -1) : new String[0];
        int outLineH = 58;
        double outH = show.output != null ? 62 + outLines.length * outLineH : 0;
        double gap = show.output != null ? 30 : 0;
        double totalH = codeH + gap + outH;
        double y = centerY - totalH / 2;

        drawCard(g, show, lang, lines, lt, cardX, cardW, y, barH, padX, padTop, fontSize, lineH, codeH);
        if (show.output != null) {
            drawOutput(g, outLines, lt, cardX, cardW, y + codeH + gap, outLineH);
        }
    }

    private static void drawCard(Graphics2D g, Show show, Lang lang, String[] lines, double lt,
            double x, double cardW, double y, int barH, int padX, int padTop, int fontSize, int lineH, double cardH) {
        double a = Ease.appear(lt, 0, 0.32);
        AffineTransform old = g.getTransform();
        g.translate(0, (1 - a) * 26);
        Composite oc = g.getComposite();
        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) a));

        g.setColor(new Color(0, 0, 0, 120));
        g.fillRoundRect((int) x, (int) y + 12, (int) cardW, (int) cardH, 30, 30);
        g.setColor(Theme.PANEL);
        g.fillRoundRect((int) x, (int) y, (int) cardW, (int) cardH, 30, 30);
        g.setColor(Theme.BORDER);
        g.setStroke(new BasicStroke(2f));
        g.drawRoundRect((int) x, (int) y, (int) cardW, (int) cardH, 30, 30);
        g.setColor(Theme.PANEL_BAR);
        g.fillRoundRect((int) x, (int) y, (int) cardW, barH, 30, 30);
        g.fillRect((int) x, (int) y + barH - 30, (int) cardW, 30);

        Color[] dots = {Colors.hex("#ff5f56"), Colors.hex("#ffbd2e"), Colors.hex("#27c93f")};
        for (int i = 0; i < 3; i++) {
            g.setColor(dots[i]);
            g.fillOval((int) x + padX + i * 36, (int) y + barH / 2 - 9, 18, 18);
        }
        g.setFont(uiPlain(28));
        FontMetrics lm = g.getFontMetrics();
        String lbl = lang.display();
        g.setColor(Theme.DIM);
        g.drawString(lbl, (int) (x + cardW - padX - lm.stringWidth(lbl)), (int) y + barH / 2 + 10);
        g.setComposite(oc);
        g.setTransform(old);

        AffineTransform old2 = g.getTransform();
        g.translate(0, (1 - a) * 26);
        g.setFont(mono(fontSize));
        FontMetrics fm = g.getFontMetrics();
        int reveal = show.reveal < 0 ? lines.length : Math.min(show.reveal, lines.length);
        int firstBaseline = (int) (y + barH + padTop + fm.getAscent());

        for (int hl : show.highlight) {
            int idx = hl - 1;
            if (idx < 0 || idx >= reveal) {
                continue;
            }
            double hb = Ease.appear(lt, 0.45, 0.35);
            if (hb <= 0) {
                continue;
            }
            int rowTop = (int) (y + barH + padTop + idx * lineH) - 8;
            double bw = (cardW - 2 * padX + 28) * hb;
            g.setColor(Colors.alpha(Theme.ACCENT, 0.16 * a));
            g.fillRoundRect((int) (x + padX - 14), rowTop, (int) bw, lineH - 2, 10, 10);
            g.setColor(Colors.alpha(Theme.ACCENT, 0.9 * a));
            g.fillRoundRect((int) (x + padX - 14), rowTop, 6, lineH - 2, 3, 3);
        }

        for (int i = 0; i < reveal; i++) {
            double la = Ease.appear(lt, 0.15 + i * 0.07, 0.3);
            if (la <= 0) {
                continue;
            }
            int baseY = firstBaseline + i * lineH;
            int cx = (int) (x + padX + (1 - la) * 22);
            for (Highlighter.Tok tok : Highlighter.tokenize(lines[i], lang)) {
                g.setColor(Colors.alpha(tok.color(), la));
                g.drawString(tok.text(), cx, baseY);
                cx += fm.stringWidth(tok.text());
            }
        }
        g.setTransform(old2);
    }

    private static void drawOutput(Graphics2D g, String[] lines, double lt, double x, double boxW, double y, int lineH) {
        double a = Ease.appear(lt, 0.55, 0.35);
        if (a <= 0) {
            return;
        }
        int padY = 30, padX = 40;
        double boxH = padY * 2 + lines.length * lineH;
        AffineTransform old = g.getTransform();
        g.translate(0, (1 - a) * 20);
        Composite oc = g.getComposite();
        g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, (float) a));
        g.setColor(Colors.hex("#0a0d13"));
        g.fillRoundRect((int) x, (int) y, (int) boxW, (int) boxH, 20, 20);
        g.setColor(Theme.ACCENT2);
        g.fillRoundRect((int) x, (int) y, 7, (int) boxH, 4, 4);
        g.setFont(mono(42));
        FontMetrics fm = g.getFontMetrics();
        int baseY = (int) (y + padY + fm.getAscent());
        for (int i = 0; i < lines.length; i++) {
            int by = baseY + i * lineH;
            g.setColor(Theme.ACCENT2);
            g.drawString("›", (int) (x + padX), by);
            g.setColor(Theme.TEXT);
            g.drawString(lines[i], (int) (x + padX + 42), by);
        }
        g.setComposite(oc);
        g.setTransform(old);
    }
}

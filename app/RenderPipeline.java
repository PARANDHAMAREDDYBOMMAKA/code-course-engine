package app;

import app.audio.Voice;
import app.content.Segment;
import app.content.Show;
import app.content.Spec;
import app.engine.Composition;
import app.engine.Overlays;
import app.engine.Renderer;
import app.engine.Scene;
import app.engine.SceneFactory;
import app.engine.TimedScene;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class RenderPipeline {

    public static String render(Spec spec, boolean silent, boolean force) throws Exception {
        List<Segment> segs = spec.segments();
        int n = segs.size();

        double[] durs;
        String audioPath = null;
        if (silent) {
            durs = estimate(segs);
        } else {
            Voice.Track tr = Voice.build(spec, force);
            durs = tr.durations();
            audioPath = tr.path();
        }

        Composition comp = new Composition(spec.width(), spec.height(), spec.fps());
        double gap = 0.35;
        double start = 0;
        for (int i = 0; i < n; i++) {
            double dur = durs[i];
            double sayEnd = start + dur;
            double end = i < n - 1 ? start + dur + gap : start + dur;
            Show show = segs.get(i).show();
            Scene sc = SceneFactory.build(show, spec.lang());
            boolean hideCaps = show.bigText != null;
            comp.scenes.add(new TimedScene(start, end, sayEnd, segs.get(i).say(), hideCaps, sc));
            start = end;
        }
        comp.overlays.add(Overlays.captions());
        comp.overlays.add(Overlays.progress());
        comp.overlays.add(Overlays.brand(spec.handle()));

        String dir = Voice.videoDir(spec);
        Files.createDirectories(Path.of(dir));
        String out = dir + "/" + (silent ? "preview.mp4" : "final.mp4");
        Renderer.render(comp, out, audioPath);
        return out;
    }

    private static double[] estimate(List<Segment> segs) {
        double[] d = new double[segs.size()];
        for (int i = 0; i < segs.size(); i++) {
            int words = segs.get(i).say().trim().split("\\s+").length;
            d[i] = Math.max(1.4, words / 2.7);
        }
        return d;
    }
}

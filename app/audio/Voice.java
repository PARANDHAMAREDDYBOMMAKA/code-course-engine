package app.audio;

import app.content.Segment;
import app.content.Spec;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class Voice {

    public record Track(String path, double[] durations) {
    }

    public static String videoDir(Spec spec) {
        return "videos/" + spec.id() + "-" + spec.slug();
    }

    public static Track build(Spec spec, boolean force) throws Exception {
        String dir = videoDir(spec);
        String segDir = dir + "/segments";
        Files.createDirectories(Path.of(segDir));

        List<Segment> segs = spec.segments();
        int n = segs.size();
        double[] durs = new double[n];
        String[] segPaths = new String[n];

        for (int i = 0; i < n; i++) {
            String p = segDir + "/seg-" + String.format("%02d", i) + ".mp3";
            segPaths[i] = p;
            if (force || !Files.exists(Path.of(p))) {
                System.out.print("\r  voice: synthesizing segment " + (i + 1) + "/" + n + "   ");
                byte[] mp3 = Tts.synthesize(segs.get(i).say());
                Files.write(Path.of(p), mp3);
            }
            durs[i] = Media.probeDuration(p);
        }
        System.out.println();

        String silence = segDir + "/_silence.mp3";
        makeSilence(silence, 0.35);

        String voice = dir + "/voice.mp3";
        concat(segPaths, silence, voice);
        return new Track(voice, durs);
    }

    private static void makeSilence(String path, double seconds) throws Exception {
        run(List.of("ffmpeg", "-y", "-f", "lavfi", "-t", String.valueOf(seconds),
                "-i", "anullsrc=r=44100:cl=mono", "-c:a", "libmp3lame", "-q:a", "9", path));
    }

    private static void concat(String[] segs, String silence, String out) throws Exception {
        List<String> inputs = new ArrayList<>();
        for (int i = 0; i < segs.length; i++) {
            inputs.add(segs[i]);
            if (i < segs.length - 1) {
                inputs.add(silence);
            }
        }
        List<String> a = new ArrayList<>(List.of("ffmpeg", "-y"));
        for (String in : inputs) {
            a.add("-i");
            a.add(in);
        }
        StringBuilder filter = new StringBuilder();
        for (int i = 0; i < inputs.size(); i++) {
            filter.append("[").append(i).append(":a]");
        }
        filter.append("concat=n=").append(inputs.size()).append(":v=0:a=1[a]");
        a.add("-filter_complex");
        a.add(filter.toString());
        a.add("-map");
        a.add("[a]");
        a.add("-c:a");
        a.add("libmp3lame");
        a.add("-q:a");
        a.add("4");
        a.add(out);
        run(a);
    }

    private static void run(List<String> args) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(args);
        pb.redirectOutput(ProcessBuilder.Redirect.DISCARD);
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);
        Process p = pb.start();
        if (p.waitFor() != 0) {
            throw new RuntimeException("ffmpeg failed (see stderr above)");
        }
    }
}

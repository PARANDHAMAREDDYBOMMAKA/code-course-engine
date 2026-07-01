package app.engine;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

public final class Encoder {
    private final Process proc;
    private final OutputStream out;

    public Encoder(int w, int h, int fps, String outPath, String audioPath) throws Exception {
        List<String> a = new ArrayList<>(List.of(
                "ffmpeg", "-y",
                "-f", "rawvideo",
                "-pix_fmt", "bgr24",
                "-s", w + "x" + h,
                "-r", String.valueOf(fps),
                "-i", "-"));
        if (audioPath != null) {
            a.add("-i");
            a.add(audioPath);
        }
        a.addAll(List.of(
                "-c:v", "libx264",
                "-pix_fmt", "yuv420p",
                "-preset", "medium",
                "-crf", "18",
                "-movflags", "+faststart"));
        if (audioPath != null) {
            a.addAll(List.of("-c:a", "aac", "-b:a", "192k", "-shortest"));
        }
        a.add(outPath);

        ProcessBuilder pb = new ProcessBuilder(a);
        pb.redirectOutput(ProcessBuilder.Redirect.DISCARD);
        pb.redirectError(ProcessBuilder.Redirect.DISCARD);
        proc = pb.start();
        out = proc.getOutputStream();
    }

    public void write(byte[] frame) throws Exception {
        out.write(frame);
    }

    public void finish() throws Exception {
        try (out) {
            out.flush();
        }
        int code = proc.waitFor();
        if (code != 0) {
            throw new RuntimeException("ffmpeg exited with code " + code);
        }
    }
}

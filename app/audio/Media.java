package app.audio;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public final class Media {

    public static double probeDuration(String path) throws Exception {
        ProcessBuilder pb = new ProcessBuilder(
                "ffprobe", "-v", "error",
                "-show_entries", "format=duration",
                "-of", "default=noprint_wrappers=1:nokey=1",
                path);
        pb.redirectError(ProcessBuilder.Redirect.DISCARD);
        Process p = pb.start();
        String out;
        try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
            out = r.readLine();
        }
        p.waitFor();
        if (out == null) {
            throw new RuntimeException("ffprobe: no duration for " + path);
        }
        return Double.parseDouble(out.trim());
    }
}

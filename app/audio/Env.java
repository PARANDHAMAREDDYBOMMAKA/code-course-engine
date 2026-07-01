package app.audio;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public final class Env {
    private static Map<String, String> cache;

    public static String get(String key, String fallback) {
        String sys = System.getenv(key);
        if (sys != null && !sys.isEmpty()) {
            return sys;
        }
        String v = load().get(key);
        return v != null ? v : fallback;
    }

    private static Map<String, String> load() {
        if (cache != null) {
            return cache;
        }
        cache = new HashMap<>();
        try {
            Path p = Path.of(".env");
            if (Files.exists(p)) {
                for (String line : Files.readAllLines(p)) {
                    String s = line.trim();
                    if (s.isEmpty() || s.startsWith("#")) {
                        continue;
                    }
                    int eq = s.indexOf('=');
                    if (eq > 0) {
                        String k = s.substring(0, eq).trim();
                        String v = s.substring(eq + 1).trim();
                        if (v.length() >= 2 && ((v.startsWith("\"") && v.endsWith("\"")) || (v.startsWith("'") && v.endsWith("'")))) {
                            v = v.substring(1, v.length() - 1);
                        }
                        cache.put(k, v);
                    }
                }
            }
        } catch (Exception e) {
            return cache;
        }
        return cache;
    }
}

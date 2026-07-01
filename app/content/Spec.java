package app.content;

import java.util.List;

public record Spec(
        String id,
        String slug,
        String title,
        String handle,
        Lang lang,
        int width,
        int height,
        int fps,
        List<String> hashtags,
        List<Segment> segments) {
}

package app.content;

public record Segment(String say, Show show) {
    public static Segment seg(String say, Show show) {
        return new Segment(say, show);
    }
}

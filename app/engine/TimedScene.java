package app.engine;

public final class TimedScene {
    public final double start;
    public final double end;
    public final double sayEnd;
    public final String say;
    public final boolean hideCaptions;
    public final Scene scene;

    public TimedScene(double start, double end, double sayEnd, String say, boolean hideCaptions, Scene scene) {
        this.start = start;
        this.end = end;
        this.sayEnd = sayEnd;
        this.say = say;
        this.hideCaptions = hideCaptions;
        this.scene = scene;
    }
}

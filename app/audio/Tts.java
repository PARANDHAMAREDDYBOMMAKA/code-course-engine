package app.audio;

public final class Tts {

    public static byte[] synthesize(String text) throws Exception {
        return switch (Config.provider()) {
            case "cartesia" -> Cartesia.tts(text);
            default -> ElevenLabs.tts(text);
        };
    }
}

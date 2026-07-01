package app.audio;

public final class Config {

    public static String provider() {
        String p = Env.get("TTS_PROVIDER", "");
        if (!p.isEmpty()) {
            return p.toLowerCase();
        }
        if (!Env.get("CARTESIA_API_KEY", "").isEmpty()) {
            return "cartesia";
        }
        return "elevenlabs";
    }

    public static String apiKey() {
        return Env.get("ELEVENLABS_API_KEY", "");
    }

    public static String voiceId() {
        return Env.get("ELEVENLABS_VOICE_ID", "pNInz6obpgDQGcFmaJgB");
    }

    public static String modelId() {
        return Env.get("ELEVENLABS_MODEL_ID", "eleven_multilingual_v2");
    }

    public static String requireApiKey() {
        String k = apiKey();
        if (k.isEmpty()) {
            throw new IllegalStateException("ELEVENLABS_API_KEY not set — add it to .env");
        }
        return k;
    }

    public static String cartesiaKey() {
        return Env.get("CARTESIA_API_KEY", "");
    }

    public static String cartesiaVoiceId() {
        return Env.get("CARTESIA_VOICE_ID", "db6b0ed5-d5d3-463d-ae85-518a07d3c2b4");
    }

    public static String cartesiaModel() {
        return Env.get("CARTESIA_MODEL", "sonic-2");
    }

    public static String cartesiaVersion() {
        return Env.get("CARTESIA_VERSION", "2024-11-13");
    }

    public static String requireCartesiaKey() {
        String k = cartesiaKey();
        if (k.isEmpty()) {
            throw new IllegalStateException("CARTESIA_API_KEY not set — add it to .env");
        }
        return k;
    }
}

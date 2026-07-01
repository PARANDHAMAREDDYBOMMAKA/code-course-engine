package app.audio;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public final class ElevenLabs {
    private static final String API = "https://api.elevenlabs.io/v1";

    public static byte[] tts(String text) throws Exception {
        String key = Config.requireApiKey();
        String body = "{"
                + "\"text\":" + json(text) + ","
                + "\"model_id\":" + json(Config.modelId()) + ","
                + "\"voice_settings\":{\"stability\":0.45,\"similarity_boost\":0.75,\"style\":0.35,\"use_speaker_boost\":true}"
                + "}";
        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(30)).build();
        HttpRequest req = HttpRequest.newBuilder(URI.create(API + "/text-to-speech/" + Config.voiceId()))
                .header("xi-api-key", key)
                .header("content-type", "application/json")
                .header("accept", "audio/mpeg")
                .timeout(Duration.ofSeconds(120))
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        HttpResponse<byte[]> res = client.send(req, HttpResponse.BodyHandlers.ofByteArray());
        if (res.statusCode() != 200) {
            throw new RuntimeException("ElevenLabs TTS " + res.statusCode() + ": " + new String(res.body()));
        }
        return res.body();
    }

    private static String json(String s) {
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> sb.append(c);
            }
        }
        return sb.append("\"").toString();
    }
}

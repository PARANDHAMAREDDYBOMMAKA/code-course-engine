package app.audio;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Cartesia {
    private static final String API = "https://api.cartesia.ai";

    public static byte[] tts(String text) throws Exception {
        String key = Config.requireCartesiaKey();
        String body = "{"
                + "\"model_id\":" + Json.str(Config.cartesiaModel()) + ","
                + "\"transcript\":" + Json.str(text) + ","
                + "\"voice\":{\"mode\":\"id\",\"id\":" + Json.str(Config.cartesiaVoiceId()) + "},"
                + "\"output_format\":{\"container\":\"mp3\",\"sample_rate\":44100,\"bit_rate\":128000},"
                + "\"language\":\"en\""
                + "}";
        HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(30)).build();
        HttpRequest req = HttpRequest.newBuilder(URI.create(API + "/tts/bytes"))
                .header("X-API-Key", key)
                .header("Cartesia-Version", Config.cartesiaVersion())
                .header("Content-Type", "application/json")
                .timeout(Duration.ofSeconds(120))
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();
        HttpResponse<byte[]> res = client.send(req, HttpResponse.BodyHandlers.ofByteArray());
        if (res.statusCode() != 200) {
            throw new RuntimeException("Cartesia TTS " + res.statusCode() + ": " + new String(res.body()));
        }
        return res.body();
    }

    public record Voice(String id, String name, String language) {
    }

    public static List<Voice> listVoices() throws Exception {
        String key = Config.requireCartesiaKey();
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest req = HttpRequest.newBuilder(URI.create(API + "/voices"))
                .header("X-API-Key", key)
                .header("Cartesia-Version", Config.cartesiaVersion())
                .GET()
                .build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        if (res.statusCode() != 200) {
            throw new RuntimeException("Cartesia voices " + res.statusCode() + ": " + res.body());
        }
        List<Voice> out = new ArrayList<>();
        Matcher m = Pattern.compile(
                "\"id\"\\s*:\\s*\"([^\"]+)\".*?\"name\"\\s*:\\s*\"([^\"]+)\".*?\"language\"\\s*:\\s*\"([^\"]+)\"",
                Pattern.DOTALL).matcher(res.body());
        while (m.find()) {
            out.add(new Voice(m.group(1), m.group(2), m.group(3)));
        }
        return out;
    }
}

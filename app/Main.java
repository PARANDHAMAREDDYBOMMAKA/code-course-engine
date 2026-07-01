package app;

import app.audio.Cartesia;
import app.audio.Config;
import app.audio.Voice;
import app.content.Content;
import app.content.Spec;

import java.util.Arrays;
import java.util.List;

public final class Main {

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            help();
            return;
        }
        String cmd = args[0];
        List<String> rest = Arrays.asList(args).subList(1, args.length);
        String arg = rest.stream().filter(a -> !a.startsWith("-")).findFirst().orElse(null);
        boolean force = rest.contains("--force");
        boolean silent = rest.contains("--silent");

        switch (cmd) {
            case "list" -> {
                for (Spec s : Content.all()) {
                    System.out.println(s.id() + "  " + pad(s.slug(), 30) + s.title());
                }
            }
            case "voices" -> {
                System.out.println("provider: " + Config.provider());
                for (Cartesia.Voice v : Cartesia.listVoices()) {
                    if (v.language().equals("en")) {
                        System.out.println(v.id() + "  " + v.name());
                    }
                }
            }
            case "voice" -> {
                if (arg == null) {
                    throw new IllegalArgumentException("usage: voice <id> [--force]");
                }
                Voice.Track tr = Voice.build(Content.find(arg), force);
                System.out.println("wrote " + tr.path());
            }
            case "render" -> {
                if (arg == null) {
                    throw new IllegalArgumentException("usage: render <id> [--silent] [--force]");
                }
                String out = RenderPipeline.render(Content.find(arg), silent, force);
                System.out.println("wrote " + out);
            }
            default -> help();
        }
    }

    private static String pad(String s, int n) {
        return s.length() >= n ? s + " " : s + " ".repeat(n - s.length());
    }

    private static void help() {
        System.out.println("Commands:");
        System.out.println("  list                              list content specs");
        System.out.println("  voice  <id> [--force]             generate narration mp3");
        System.out.println("  render <id> [--silent] [--force]  render video (--silent = no audio)");
    }
}

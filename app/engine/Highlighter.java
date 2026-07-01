package app.engine;

import app.content.Lang;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Highlighter {

    public record Tok(String text, Color color) {
    }

    private static final Map<Lang, Set<String>> KW = Map.of(
            Lang.PYTHON, Set.of("def", "class", "import", "from", "return", "for", "while", "if", "else",
                    "elif", "in", "not", "and", "or", "with", "as", "None", "True", "False", "lambda",
                    "yield", "pass", "break", "continue", "try", "except", "finally", "raise"),
            Lang.JAVASCRIPT, Set.of("const", "let", "var", "function", "return", "for", "while", "if", "else",
                    "import", "from", "export", "default", "class", "new", "await", "async", "of", "in",
                    "null", "undefined", "true", "false", "typeof", "instanceof", "throw", "try", "catch"),
            Lang.TYPESCRIPT, Set.of("const", "let", "var", "function", "return", "for", "while", "if", "else",
                    "import", "from", "export", "default", "class", "new", "await", "async", "of", "in",
                    "null", "undefined", "true", "false", "interface", "type", "satisfies", "as", "never",
                    "number", "string", "boolean", "readonly", "extends", "keyof", "typeof", "enum"));

    private static final Map<Lang, Set<String>> BI = Map.of(
            Lang.PYTHON, Set.of("print", "len", "range", "enumerate", "zip", "map", "filter", "dict",
                    "list", "set", "str", "int", "float"),
            Lang.JAVASCRIPT, Set.of("console", "Object", "Array", "Math", "JSON", "structuredClone", "Promise"),
            Lang.TYPESCRIPT, Set.of("console", "Object", "Array", "Math", "JSON", "structuredClone",
                    "Promise", "Record", "Partial"));

    private static final Pattern RE = Pattern.compile(
            "\"(?:[^\"\\\\]|\\\\.)*\"|'(?:[^'\\\\]|\\\\.)*'|`(?:[^`\\\\]|\\\\.)*`"
                    + "|\\b\\d+(?:\\.\\d+)?\\b|[A-Za-z_]\\w*|\\s+|[^\\sA-Za-z0-9_]");

    public static List<Tok> tokenize(String line, Lang lang) {
        Set<String> kw = KW.getOrDefault(lang, Set.of());
        Set<String> bi = BI.getOrDefault(lang, Set.of());
        String mark = lang == Lang.PYTHON ? "#" : "//";
        int ci = findComment(line, mark);
        String code = ci >= 0 ? line.substring(0, ci) : line;
        String comment = ci >= 0 ? line.substring(ci) : "";

        List<String> raw = new ArrayList<>();
        Matcher m = RE.matcher(code);
        while (m.find()) {
            raw.add(m.group());
        }

        List<Tok> tokens = new ArrayList<>();
        for (int i = 0; i < raw.size(); i++) {
            String tok = raw.get(i);
            Color color = Theme.TEXT;
            if (tok.matches("^[\"'`].*")) {
                color = Theme.STR;
            } else if (tok.matches("^\\d.*")) {
                color = Theme.NUM;
            } else if (tok.matches("^[A-Za-z_]\\w*$")) {
                if (kw.contains(tok)) {
                    color = Theme.KW;
                } else if (bi.contains(tok)) {
                    color = Theme.FUNC;
                } else {
                    String next = i + 1 < raw.size() ? raw.get(i + 1) : "";
                    color = next.equals("(") ? Theme.FUNC : Theme.TEXT;
                }
            } else if (tok.trim().isEmpty()) {
                color = Theme.TEXT;
            } else {
                color = Theme.PUNCT;
            }
            tokens.add(new Tok(tok, color));
        }
        if (!comment.isEmpty()) {
            tokens.add(new Tok(comment, Theme.COMMENT));
        }
        return tokens;
    }

    private static int findComment(String line, String mark) {
        char inStr = 0;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (inStr != 0) {
                if (c == inStr && (i == 0 || line.charAt(i - 1) != '\\')) {
                    inStr = 0;
                }
            } else if (c == '"' || c == '\'' || c == '`') {
                inStr = c;
            } else if (line.startsWith(mark, i)) {
                return i;
            }
        }
        return -1;
    }
}

package app.content;

public enum Lang {
    PYTHON,
    JAVASCRIPT,
    TYPESCRIPT;

    public String display() {
        return switch (this) {
            case PYTHON -> "python";
            case JAVASCRIPT -> "javascript";
            case TYPESCRIPT -> "typescript";
        };
    }
}

package app.content;

public final class Show {
    public String heading;
    public String kicker;
    public String bigText;
    public String subtitle;
    public String term;
    public String definition;
    public String[] bullets = new String[0];
    public String code;
    public Lang codeLang;
    public int reveal = -1;
    public int[] highlight = new int[0];
    public String note;
    public String output;

    public static Show of() {
        return new Show();
    }

    public Show heading(String s) {
        this.heading = s;
        return this;
    }

    public Show kicker(String s) {
        this.kicker = s;
        return this;
    }

    public Show big(String s, String sub) {
        this.bigText = s;
        this.subtitle = sub;
        return this;
    }

    public Show define(String term, String definition) {
        this.term = term;
        this.definition = definition;
        return this;
    }

    public Show bullets(String... b) {
        this.bullets = b;
        return this;
    }

    public Show code(String s) {
        this.code = s;
        return this;
    }

    public Show lang(Lang l) {
        this.codeLang = l;
        return this;
    }

    public Show reveal(int n) {
        this.reveal = n;
        return this;
    }

    public Show highlight(int... lines) {
        this.highlight = lines;
        return this;
    }

    public Show note(String s) {
        this.note = s;
        return this;
    }

    public Show output(String s) {
        this.output = s;
        return this;
    }
}

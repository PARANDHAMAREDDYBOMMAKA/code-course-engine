package app.content;

import java.util.List;

public final class Content {

    public static List<Spec> all() {
        return List.of(
                Episode01.spec(),
                Episode02.spec(),
                Episode03.spec(),
                Episode04.spec(),
                Episode05.spec(),
                Episode06.spec(),
                Episode07.spec(),
                Episode08.spec(),
                Episode09.spec(),
                Episode10.spec(),
                Video01.spec());
    }

    public static Spec find(String idOrSlug) {
        for (Spec s : all()) {
            if (s.id().equals(idOrSlug) || s.slug().equals(idOrSlug)
                    || (s.id() + "-" + s.slug()).equals(idOrSlug)) {
                return s;
            }
        }
        throw new IllegalArgumentException("No content spec matching \"" + idOrSlug + "\"");
    }
}

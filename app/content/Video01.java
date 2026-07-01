package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Video01 {

    public static Spec spec() {
        return new Spec(
                "01",
                "self-documenting-fstrings",
                "Stop typing print labels forever",
                "@yourhandle",
                Lang.PYTHON,
                1080, 1920, 30,
                List.of("#python", "#pythontips", "#coding", "#programming", "#devtips"),
                List.of(
                        seg("Still writing print, quote, count, comma count? There's a much faster way.",
                                Show.of().big("Debug Python\nin half the keystrokes", "the f-string equals trick")),

                        seg("The old way: you type the label and the value by hand. Miss a rename, and your logs start lying to you.",
                                Show.of().heading("THE OLD WAY")
                                        .code("count = 5\nprint(\"count =\", count)")
                                        .highlight(2)
                                        .note("You repeat the name by hand")),

                        seg("Here's the secret. Put an equals sign inside the f-string, right after the variable.",
                                Show.of().heading("THE TRICK")
                                        .code("count = 5\nprint(f\"{count=}\")")
                                        .highlight(2)),

                        seg("Python prints the name and the value for you. Count equals five.",
                                Show.of().heading("THE TRICK")
                                        .code("count = 5\nprint(f\"{count=}\")")
                                        .highlight(2)
                                        .output("count=5")),

                        seg("It even works with a full expression, evaluated live inside the braces.",
                                Show.of().heading("GOES FURTHER")
                                        .code("price = 4.5\nprint(f\"{count * price=}\")")
                                        .highlight(2)
                                        .output("count * price=22.5")),

                        seg("Add a format spec after the equals to clean up your numbers.",
                                Show.of().heading("GOES FURTHER")
                                        .code("print(f\"{price=:.2f}\")")
                                        .highlight(1)
                                        .output("price=4.50")),

                        seg("One equals sign. Half the keystrokes. Save this for your next bug.",
                                Show.of().big("Save it.\nUse it today.", "follow for daily dev tips"))));
    }
}

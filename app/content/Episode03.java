package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode03 {

    private static final String[] METHODS = {
            ".upper() / .lower() change case",
            ".strip() trims whitespace",
            ".replace() swaps text",
            ".split() breaks into a list"
    };

    private static final String[] RECAP = {
            "Strings hold text in quotes",
            "Index, slice, and measure length",
            "Methods reshape your text",
            "f-strings build clean output",
            "input() reads, then you convert"
    };

    public static Spec spec() {
        return new Spec(
                "py3",
                "strings-and-input",
                "Strings & User Input",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("Every app you love talks to you in words, and it listens too. Today we unlock text in Python: how to store it, shape it, and read what a user types back.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 3").big("Strings &\nUser Input", "text, methods, and input()")),

                        seg("So what exactly is a string? At its heart it is Python's way of holding text, and once you can hold text, you can bend it to your will.",
                                Show.of().kicker("THE BASICS").define("String", "A sequence of characters, like letters, digits, and symbols, stored as text.")),

                        seg("You create a string by wrapping characters in quotes. Single or double quotes both work, so pick whichever keeps your text readable.",
                                Show.of().heading("Creating strings").code("a = 'hello'\nb = \"world\"\nprint(a, b)").reveal(3)),

                        seg("Run that and Python happily prints both words side by side. The quote style you chose made no difference to the result at all.",
                                Show.of().heading("Creating strings").code("a = 'hello'\nb = \"world\"\nprint(a, b)").output("hello world")),

                        seg("Need text that spans several lines? Triple quotes let a string breathe across multiple rows, keeping every line break exactly as you typed it.",
                                Show.of().heading("Multiline text").code("poem = \"\"\"line one\nline two\"\"\"\nprint(poem)").reveal(3).highlight(1, 2)),

                        seg("Printing it shows both lines, one under the other. Triple-quoted strings are perfect for messages, addresses, or anything with natural breaks.",
                                Show.of().heading("Multiline text").code("poem = \"\"\"line one\nline two\"\"\"\nprint(poem)").output("line one\nline two")),

                        seg("Strings love to join. The plus sign glues two strings into one, an operation we call concatenation. Just remember it only works string to string.",
                                Show.of().heading("Joining strings").code("first = \"Ada\"\ngreet = \"Hi \" + first\nprint(greet)").reveal(3)),

                        seg("And there it is, a friendly greeting stitched together from two pieces. You built a brand new string without touching either original.",
                                Show.of().heading("Joining strings").code("first = \"Ada\"\ngreet = \"Hi \" + first\nprint(greet)").output("Hi Ada")),

                        seg("The star does something fun too. Multiply a string by a number and Python repeats it that many times, which is great for quick separators.",
                                Show.of().heading("Repeating strings").code("line = \"=\" * 5\nprint(line)").reveal(2)),

                        seg("Five equals signs appear instantly. No loop, no fuss, just multiplication doing the boring repetitive work for you.",
                                Show.of().heading("Repeating strings").code("line = \"=\" * 5\nprint(line)").output("=====")),

                        seg("How long is a string? The len function counts every character, including spaces, and hands you back that total as a number.",
                                Show.of().heading("Length").code("word = \"Python\"\nprint(len(word))").reveal(2)),

                        seg("Python counts six characters. Spaces, symbols, and digits all count too, so len always reflects the true size of your text.",
                                Show.of().heading("Length").code("word = \"Python\"\nprint(len(word))").output("6")),

                        seg("Every character has an address called an index, and counting starts at zero. So position zero is the very first letter, not the second.",
                                Show.of().heading("Indexing").define("Index", "A position number for each character, starting at 0 for the first one.")),

                        seg("Grab the first letter with square brackets and a zero. Want the last letter? Negative one counts backwards from the end, no length math needed.",
                                Show.of().heading("Indexing").code("word = \"Python\"\nprint(word[0])\nprint(word[-1])").reveal(3).highlight(2, 3)),

                        seg("Index zero gives us capital P, and index negative one gives us n. Positive counts forward, negative counts backward. Both are equally handy.",
                                Show.of().heading("Indexing").code("word = \"Python\"\nprint(word[0])\nprint(word[-1])").output("P\nn")),

                        seg("Sometimes you want a chunk, not a single letter. Slicing pulls out a range using a start and a stop, where the stop index is left out.",
                                Show.of().heading("Slicing").code("word = \"Python\"\nprint(word[0:3])").reveal(2).highlight(2)),

                        seg("You get Pyt, the characters at positions zero, one, and two. The stop value three marks where to halt, so it is never included itself.",
                                Show.of().heading("Slicing").code("word = \"Python\"\nprint(word[0:3])").output("Pyt")),

                        seg("Strings come with built-in tools called methods. Here are four you will reach for constantly, so let me walk through them one by one.",
                                Show.of().heading("String methods").bullets(METHODS).reveal(1)),

                        seg("Upper and lower flip the case of your text, turning everything loud or everything quiet. Great for comparing input without worrying about capitals.",
                                Show.of().heading("String methods").bullets(METHODS).reveal(2)),

                        seg("Strip cleans up stray spaces at the front and back of a string, which is a lifesaver when users accidentally add extra blanks.",
                                Show.of().heading("String methods").bullets(METHODS).reveal(3)),

                        seg("Replace swaps one piece of text for another, and split chops a string into a list wherever it finds your chosen separator. Powerful stuff.",
                                Show.of().heading("String methods").bullets(METHODS).reveal(4)),

                        seg("Let me show two of them together. We shout a word with upper, then swap a letter with replace, chaining our text through transformations.",
                                Show.of().heading("Methods in action").code("s = \"hello\"\nprint(s.upper())\nprint(s.replace(\"l\", \"L\"))").reveal(3).highlight(2, 3)),

                        seg("Upper hands back HELLO, and replace gives us heLLo with both L's swapped. Notice the original string s never changed underneath us.",
                                Show.of().heading("Methods in action").code("s = \"hello\"\nprint(s.upper())\nprint(s.replace(\"l\", \"L\"))").output("HELLO\nheLLo")),

                        seg("Now the modern way to build strings: f-strings. Put an f before the quote and drop variables right inside curly braces. Clean and readable.",
                                Show.of().heading("f-strings").code("name = \"Ada\"\nprint(f\"Hi {name}\")").reveal(2).highlight(2)),

                        seg("Python swaps the braces for the value and prints Hi Ada. No plus signs, no clutter, just your text with holes filled in automatically.",
                                Show.of().heading("f-strings").code("name = \"Ada\"\nprint(f\"Hi {name}\")").output("Hi Ada")),

                        seg("Text can also flow the other direction, from the user to your program. The input function pauses and waits for someone to type a response.",
                                Show.of().heading("Reading input").define("input()", "Pauses your program, reads a typed line, and returns it as a string.")),

                        seg("You show a prompt, the user types, and whatever they enter lands in your variable. Here we ask for a name and greet them warmly.",
                                Show.of().heading("Reading input").code("name = input(\"Name? \")\nprint(f\"Hi {name}\")").reveal(2).highlight(1)),

                        seg("Here is the catch that trips up beginners. Even if someone types a number, input always returns a string. Text in means text out, every time.",
                                Show.of().heading("Watch out").define("Gotcha", "input() always gives back a string, even when the user types digits.")),

                        seg("So we convert. int turns a string into a whole number, float into a decimal, and str turns numbers back into text when you need it.",
                                Show.of().heading("Type conversion").code("n = int(\"42\")\nf = float(\"3.5\")\nprint(n + 1, f)").reveal(3).highlight(1, 2)),

                        seg("Now Python treats them as real numbers, so n plus one gives forty-three and our float prints cleanly. Conversion unlocks the math.",
                                Show.of().heading("Type conversion").code("n = int(\"42\")\nf = float(\"3.5\")\nprint(n + 1, f)").output("43 3.5")),

                        seg("Let's tie it all together. We ask for a name and an age, convert the age to a number, then build a friendly message with an f-string.",
                                Show.of().heading("Mini example").code("name = input(\"Name? \")\nage = int(input(\"Age? \"))\nprint(f\"{name} is {age}\")").reveal(3).highlight(2, 3)),

                        seg("Imagine the user types Ada and thirty-six. Our program echoes back a tidy sentence, proving input, conversion, and f-strings all working as a team.",
                                Show.of().heading("Mini example").code("name = input(\"Name? \")\nage = int(input(\"Age? \"))\nprint(f\"{name} is {age}\")").output("Ada is 36")),

                        seg("Look how far you have come. Let me pull the big ideas together so they stick before we move on to the next episode.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(1)),

                        seg("You learned that strings hold text inside quotes, and that you can index into them, slice out ranges, and measure their length with len.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(3)),

                        seg("You met powerful string methods, discovered f-strings for clean output, and saw how input reads text that you convert into numbers.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(5)),

                        seg("Next up we leave single values behind and start grouping them. Lists, tuples, dictionaries, and sets are how Python handles collections of data.",
                                Show.of().kicker("EPISODE 4 · COMING NEXT").big("Lists, Tuples,\nDicts & Sets", "subscribe to continue"))));
    }
}

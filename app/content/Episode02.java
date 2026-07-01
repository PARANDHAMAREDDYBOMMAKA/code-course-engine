package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode02 {

    private static final String[] NAMING = {
            "lowercase_with_underscores",
            "start with a letter or _",
            "names are case-sensitive",
            "avoid reserved words"
    };

    private static final String[] TYPES = {
            "int - whole numbers",
            "float - decimals",
            "str - text",
            "bool - True or False"
    };

    private static final String[] RECAP = {
            "variables store values",
            "four core types: int float str bool",
            "type() reveals a type",
            "math, comparison, logic operators",
            "augmented assignment saves typing"
    };

    public static Spec spec() {
        return new Spec(
                "py2",
                "variables-and-data-types",
                "Variables & Data Types",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("Every program you will ever write needs to remember things, and today you learn exactly how Python does it with variables and the data types that live inside them.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 2").big("Variables &\nData Types", "the building blocks of every program")),

                        seg("Quick recap from episode one before we dive in. A variable is really just a labeled box in memory, a name you attach to a value so you can use it again later.",
                                Show.of().kicker("QUICK RECAP").define("Variable", "a name that points to a value stored in memory")),

                        seg("You create one with a single equals sign. On the left goes the name, on the right goes the value, and Python quietly stores it away for you.",
                                Show.of().heading("Assignment").code("score = 100").reveal(1)),

                        seg("Now, you cannot name variables anything you want. Python has a few simple rules, and learning them now saves you from confusing errors later on.",
                                Show.of().heading("Naming rules").bullets(NAMING).reveal(1)),

                        seg("First, the convention is lowercase words separated by underscores. So user_name, not userName. This style keeps your code readable and consistent with other Python programmers.",
                                Show.of().heading("Naming rules").bullets(NAMING).reveal(1)),

                        seg("Second, a name must start with a letter or an underscore, never a digit. So user1 is fine, but 1user will make Python complain immediately.",
                                Show.of().heading("Naming rules").bullets(NAMING).reveal(2)),

                        seg("Third, names are case-sensitive. This means age and Age are two completely different variables, so watch your capitalization carefully or you will chase a silent bug.",
                                Show.of().heading("Naming rules").bullets(NAMING).reveal(3)),

                        seg("And finally, avoid reserved words. Python keeps a handful of words like if, for, and class for itself, so you cannot use them as your own variable names.",
                                Show.of().heading("Naming rules").bullets(NAMING).reveal(4)),

                        seg("Great. Now let us talk about what actually goes inside these boxes. Python has four core data types you will use constantly, so let us meet them one by one.",
                                Show.of().heading("Core data types").bullets(TYPES).reveal(1)),

                        seg("The first is int, short for integer. These are whole numbers with no decimal point, like your age, a count of items, or a score in a game.",
                                Show.of().heading("Core data types").bullets(TYPES).reveal(1)),

                        seg("Next is float, a number that has a decimal point. Prices, measurements, and averages all live here, anything where fractions of a whole matter.",
                                Show.of().heading("Core data types").bullets(TYPES).reveal(2)),

                        seg("Then comes str, short for string, which is simply text. You wrap it in quotes, and it can hold names, messages, or entire paragraphs.",
                                Show.of().heading("Core data types").bullets(TYPES).reveal(3)),

                        seg("Last is bool, the boolean type. It holds just two possible values, True or False, and it powers every decision your programs will ever make.",
                                Show.of().heading("Core data types").bullets(TYPES).reveal(4)),

                        seg("Let us see all four in action. Here I assign one value of each type. Notice the strings get quotes, and True is capitalized because Python is picky about that.",
                                Show.of().heading("One of each type").code("age = 30\nprice = 4.5\nname = \"Ada\"\nis_ready = True").highlight(1, 2, 3, 4)),

                        seg("If we print each of these, Python shows us the values exactly as we stored them, the number, the decimal, the text without quotes, and the boolean.",
                                Show.of().heading("The values").code("print(age)\nprint(price)\nprint(name)\nprint(is_ready)").output("30\n4.5\nAda\nTrue")),

                        seg("Sometimes you want Python to tell you what type a value actually is. For that, there is a handy built-in function called type. You just pass it a value.",
                                Show.of().kicker("BUILT-IN").define("type()", "returns the data type of any value you give it")),

                        seg("Watch what happens. I ask for the type of age and the type of price, and Python reports back the class of each one clearly.",
                                Show.of().heading("Checking a type").code("print(type(age))\nprint(type(price))").output("<class 'int'>\n<class 'float'>")),

                        seg("This is incredibly useful when a program misbehaves. Checking the type of a variable is often the fastest way to spot why your math or logic went wrong.",
                                Show.of().heading("Why it matters").define("Debugging tip", "print type() when a value behaves unexpectedly")),

                        seg("Now for the fun part, doing things with numbers. Python gives you the operators you already know from school, plus a couple of clever extras.",
                                Show.of().heading("Arithmetic").code("a = 7\nb = 2\nprint(a + b)\nprint(a - b)").output("9\n5")),

                        seg("Multiplication uses a star, and regular division uses a slash. Notice that dividing always gives you a float, even when the numbers divide evenly.",
                                Show.of().heading("Arithmetic").code("print(a * b)\nprint(a / b)").output("14\n3.5")),

                        seg("Here are the two extras. A double slash does floor division, throwing away the remainder, while the percent sign gives you only the remainder that was left behind.",
                                Show.of().heading("Floor and modulo").code("print(a // b)\nprint(a % b)").output("3\n1")),

                        seg("And a double star raises a number to a power. So two to the power of five is thirty-two, no imported math library required.",
                                Show.of().heading("Exponents").code("print(2 ** 5)").output("32")),

                        seg("Next up, comparison operators. These ask a question and hand back a boolean, either True or False, which is exactly what conditions need.",
                                Show.of().heading("Comparisons").code("print(5 == 5)\nprint(5 != 3)").output("True\nTrue")),

                        seg("You also have less than, greater than, and their or-equal-to cousins. Each one compares two values and answers with a simple True or False.",
                                Show.of().heading("Comparisons").code("print(3 < 5)\nprint(9 >= 10)").output("True\nFalse")),

                        seg("Booleans get even more powerful when you combine them with logical operators. And requires both sides to be true, while or only needs one side.",
                                Show.of().heading("Logic: and / or").code("print(True and False)\nprint(True or False)").output("False\nTrue")),

                        seg("The third logical operator is not, which simply flips a boolean to its opposite. True becomes False, and False becomes True. Simple and handy.",
                                Show.of().heading("Logic: not").code("print(not True)").output("False")),

                        seg("Now here is a shortcut you will love. When you want to update a variable using its own value, augmented assignment lets you do it in one tidy step.",
                                Show.of().kicker("SHORTCUT").define("Augmented assignment", "combine an operation with assignment in one move")),

                        seg("Instead of writing count equals count plus one, you write count plus equals one. It reads the current value, adds, and stores the result back automatically.",
                                Show.of().heading("Plus equals").code("count = 10\ncount += 1\nprint(count)").output("11")),

                        seg("The same trick works for subtraction and multiplication too. Minus equals shrinks a value, and star equals scales it up, all in a single clean line.",
                                Show.of().heading("More shortcuts").code("count -= 4\ncount *= 2\nprint(count)").output("14")),

                        seg("You will reach for these constantly, especially inside loops, where you are updating a running total or a counter over and over again.",
                                Show.of().heading("Where you use it").define("Common use", "totals, counters, and scores inside loops")),

                        seg("Let us pull everything together with one small example that uses several ideas at once, a tiny cart calculation from start to finish.",
                                Show.of().heading("Putting it together").code("price = 4.5\nqty = 3\ntotal = price * qty\nprint(total)").highlight(3).output("13.5")),

                        seg("See how naturally it flows? A float, an integer, some arithmetic, and a print. Everything you learned today working side by side in real code.",
                                Show.of().heading("It all connects").define("Big idea", "small pieces combine into useful programs")),

                        seg("Let us recap what you now know, because you covered a lot. Take a breath, because these fundamentals show up in every single Python program.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(1)),

                        seg("You learned that variables store values, and that Python has four core data types, int, float, str, and bool, that you will use every day.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(2)),

                        seg("You met the type function for inspecting values, and you explored math, comparison, and logical operators for calculating and making decisions.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(4)),

                        seg("And you picked up augmented assignment, the shortcut that keeps your updates short and readable. That is a genuinely solid foundation to build on.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(5)),

                        seg("In the next episode we go deeper into strings and learn how to talk to your user, reading input from the keyboard and shaping text into anything you want.",
                                Show.of().kicker("EPISODE 3 · COMING NEXT").big("Strings &\nUser Input", "subscribe to continue"))));
    }
}

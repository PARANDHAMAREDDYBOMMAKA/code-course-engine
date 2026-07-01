package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode05 {

    private static final String[] RECAP = {
            "if / elif / else make decisions",
            "for loops handle known counts",
            "while loops run until a condition",
            "break and continue steer the flow"
    };

    public static Spec spec() {
        return new Spec(
                "py5",
                "control-flow",
                "Control Flow: if, for, while",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("So far your programs have run straight down the page, one line after another, but real programs need to make choices and repeat work, and that is exactly what control flow gives you.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 5").big("Control Flow", "teach your code to decide and repeat")),

                        seg("Control flow is the part of programming that decides which lines run, in what order, and how many times. Master it and your code stops being a list and starts being logic.",
                                Show.of().kicker("THE BIG IDEA").define("Control flow", "making decisions and repeating actions in code")),

                        seg("Every decision starts with a boolean, a value that is either True or False. When you compare two things, Python hands you back one of those two answers.",
                                Show.of().heading("Booleans").code("print(5 > 3)\nprint(2 == 4)").highlight(1, 2).reveal(2)),

                        seg("Run that and Python prints True for the first comparison and False for the second. These little answers are the fuel that every decision in your program burns.",
                                Show.of().heading("Booleans").code("print(5 > 3)\nprint(2 == 4)").output("True\nFalse")),

                        seg("The if statement is your first decision maker. You write if, then a condition, then a colon, and the code that should run only when that condition is True.",
                                Show.of().heading("The if statement").code("temp = 30\nif temp > 25:\n    print(\"It is hot\")").highlight(2).reveal(3)),

                        seg("Two things are non negotiable here. The line ends with a colon, and the body is indented four spaces. That indentation is how Python knows which lines belong inside the if.",
                                Show.of().heading("Indentation matters").code("temp = 30\nif temp > 25:\n    print(\"It is hot\")").highlight(2, 3)),

                        seg("Since temp is thirty, the condition is True, so Python steps inside and prints the message. If it were cooler, that indented line would simply be skipped.",
                                Show.of().heading("The if statement").code("temp = 30\nif temp > 25:\n    print(\"It is hot\")").output("It is hot")),

                        seg("But what if you also want a plan for when the condition is False? That is where else comes in. It catches every case that the if did not.",
                                Show.of().heading("if / else").code("age = 15\nif age >= 18:\n    print(\"Adult\")\nelse:\n    print(\"Minor\")").highlight(2, 4).reveal(5)),

                        seg("Age is fifteen, so the condition is False, Python skips the if body and runs the else instead, printing Minor. Exactly one of the two branches always runs.",
                                Show.of().heading("if / else").code("age = 15\nif age >= 18:\n    print(\"Adult\")\nelse:\n    print(\"Minor\")").output("Minor")),

                        seg("When you have more than two possibilities, chain them with elif, short for else if. Python checks each condition in order and stops at the first one that is True.",
                                Show.of().heading("if / elif / else").code("score = 82\nif score >= 90:\n    print(\"A\")\nelif score >= 80:\n    print(\"B\")\nelse:\n    print(\"C\")").highlight(2, 4, 6).reveal(8)),

                        seg("Here the score is eighty two. The first test fails, the elif passes because it is at least eighty, so Python prints B and never even looks at the else.",
                                Show.of().heading("if / elif / else").code("score = 82\nif score >= 90:\n    print(\"A\")\nelif score >= 80:\n    print(\"B\")\nelse:\n    print(\"C\")").output("B")),

                        seg("Conditions get powerful when you combine comparisons with the logical words and, or, and not. Use and when both sides must be True, and or when just one is enough.",
                                Show.of().heading("Combining conditions").code("age = 20\nok = age > 18 and age < 65\nprint(ok)").highlight(2).reveal(3)),

                        seg("Age is twenty, which is above eighteen and below sixty five, so both sides are True and the whole expression is True. Combining tests like this lets one line ask a rich question.",
                                Show.of().heading("Combining conditions").code("age = 20\nok = age > 18 and age < 65\nprint(ok)").output("True")),

                        seg("Decisions are half the story. The other half is repetition, and the for loop is the cleanest way to repeat a fixed number of times using the range function.",
                                Show.of().heading("The for loop").code("for i in range(3):\n    print(i)").highlight(1).reveal(2)),

                        seg("Range of three gives you the numbers zero, one, and two. The loop runs its body once for each, and i holds the current number every time around.",
                                Show.of().heading("The for loop").code("for i in range(3):\n    print(i)").output("0\n1\n2")),

                        seg("A for loop is not limited to numbers. Point it at a list and it walks through every item one at a time, handing each to your variable in turn.",
                                Show.of().heading("Looping a list").code("fruits = [\"apple\", \"pear\"]\nfor f in fruits:\n    print(f)").highlight(2).reveal(3)),

                        seg("Each trip through the loop, f becomes the next fruit, so Python prints apple and then pear. This is the everyday way to process every element in a collection.",
                                Show.of().heading("Looping a list").code("fruits = [\"apple\", \"pear\"]\nfor f in fruits:\n    print(f)").output("apple\npear")),

                        seg("Sometimes you do not know how many times to loop in advance, only that you should keep going until something changes. That is the job of the while loop.",
                                Show.of().heading("The while loop").code("n = 3\nwhile n > 0:\n    print(n)\n    n -= 1").highlight(2).reveal(4)),

                        seg("This counts down from three. As long as n is greater than zero, Python prints it and subtracts one. When n hits zero the condition fails and the loop stops.",
                                Show.of().heading("The while loop").code("n = 3\nwhile n > 0:\n    print(n)\n    n -= 1").output("3\n2\n1")),

                        seg("Watch out though. If the condition never becomes False, a while loop runs forever, so always make sure something inside the loop moves you toward the exit.",
                                Show.of().kicker("A WARNING").define("Infinite loop", "a loop whose condition never becomes False")),

                        seg("You can also bail out of any loop the instant you are done using break. The moment Python hits break, it leaves the loop immediately, no matter what the condition says.",
                                Show.of().heading("break").code("for i in range(10):\n    if i == 3:\n        break\n    print(i)").highlight(3).reveal(4)),

                        seg("This loop would count to nine, but when i reaches three we break out early, so only zero, one, and two ever make it to the screen.",
                                Show.of().heading("break").code("for i in range(10):\n    if i == 3:\n        break\n    print(i)").output("0\n1\n2")),

                        seg("Where break stops the whole loop, continue only skips the rest of the current pass and jumps straight to the next iteration. The loop itself keeps going.",
                                Show.of().heading("continue").code("for i in range(5):\n    if i == 2:\n        continue\n    print(i)").highlight(3).reveal(4)),

                        seg("Here, when i is two, continue skips the print for that one round, so you see zero, one, three, and four. Two is the only number that gets left out.",
                                Show.of().heading("continue").code("for i in range(5):\n    if i == 2:\n        continue\n    print(i)").output("0\n1\n3\n4")),

                        seg("Now let us put the pieces together. We loop over one to five, use a condition to skip the even numbers, and print only the odd ones.",
                                Show.of().heading("Putting it together").code("for i in range(1, 6):\n    if i % 2 == 0:\n        continue\n    print(i)").highlight(2, 3).reveal(4)),

                        seg("The modulo operator gives the remainder, so i mod two equals zero spots the evens. We continue past those, and what survives is one, three, and five, the odd numbers.",
                                Show.of().heading("Putting it together").code("for i in range(1, 6):\n    if i % 2 == 0:\n        continue\n    print(i)").output("1\n3\n5")),

                        seg("That is control flow. Let us pull the ideas together so they stick before you go and write some loops of your own.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(1)),

                        seg("First, if, elif, and else are how your program makes decisions, running different code depending on whether a condition turns out True or False.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(1)),

                        seg("Second, reach for a for loop when you know how many times you want to repeat, like walking through a range of numbers or every item in a list.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(2)),

                        seg("Third, use a while loop when you want to keep going until some condition changes, and remember to make sure that condition eventually becomes False.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(3)),

                        seg("And fourth, break and continue give you fine control inside a loop, letting you stop early or skip a single pass whenever you need to.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(4)),

                        seg("You can now make your programs decide and repeat, which is a huge leap. Next episode we bundle logic into reusable functions so you stop repeating yourself for good.",
                                Show.of().kicker("EPISODE 6 · COMING NEXT").big("Functions", "subscribe to continue"))));
    }
}

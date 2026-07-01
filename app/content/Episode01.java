package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode01 {

    private static final String[] WHY = {
            "Reads almost like plain English",
            "Batteries included: a huge standard library",
            "Massive community and ready-made libraries",
            "Runs everywhere: Windows, Mac, Linux",
    };

    private static final String[] BUILD = {
            "Websites and web apps",
            "Data science, AI and machine learning",
            "Automation and scripting",
            "Games, desktop apps and tools",
            "Almost anything you can imagine",
    };

    private static final String[] RECAP = {
            "Python: a high-level, general-purpose language",
            "Readable, batteries-included, cross-platform",
            "You ran print, variables, and math",
            "Next: data types and variables in depth",
    };

    public static Spec spec() {
        return new Spec(
                "py1",
                "what-is-python",
                "What is Python?",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("What is Python? You've heard the name everywhere. In web development, in artificial intelligence, in data science, even in simple automation. Over the next few minutes, you'll understand exactly what Python is, why it took over the world, and you'll write and run your very first program. We start from absolute zero.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 1").big("What is Python?", "from zero to your first program")),

                        seg("Let's begin with the big picture. At its core, Python is a programming language.",
                                Show.of().heading("THE BIG PICTURE").define("Python", "One of the most popular programming languages in the world.")),

                        seg("And a programming language is simply a way for you to give instructions to a computer. You write commands in a form that both you and the machine can understand, and the computer carries them out, step by step.",
                                Show.of().heading("THE BIG PICTURE").define("Programming language", "A way to give a computer instructions it can follow.")),

                        seg("But Python is a special kind of language. It is described as high-level and general-purpose. These two words are the secret to why Python is so loved, so let's unpack them.",
                                Show.of().heading("TWO KEY WORDS").bullets("High-level: you focus on ideas, not hardware", "General-purpose: good for almost any task").reveal(1)),

                        seg("High-level means Python hides the messy, complicated details of how a computer really works. Things like memory and processors. You focus on your idea, and Python handles the machine.",
                                Show.of().heading("TWO KEY WORDS").bullets("High-level: you focus on ideas, not hardware", "General-purpose: good for almost any task").reveal(1)),

                        seg("General-purpose means Python is not locked to a single job. The same language builds websites, trains AI models, analyzes data, and automates boring tasks. One language, many worlds.",
                                Show.of().heading("TWO KEY WORDS").bullets("High-level: you focus on ideas, not hardware", "General-purpose: good for almost any task").reveal(2)),

                        seg("Here's a quick bit of history, because it explains a lot. Python was created by a developer named Guido van Rossum and first released back in 1991.",
                                Show.of().heading("A LITTLE HISTORY").define("Created in 1991", "By Guido van Rossum, who wanted a language that was fun and easy to read.")),

                        seg("And no, it is not named after the snake. Guido named it after Monty Python's Flying Circus, the British comedy show. He wanted programming to feel light and fun, not intimidating.",
                                Show.of().heading("A LITTLE HISTORY").define("The name", "From Monty Python, the comedy show, not the snake.")),

                        seg("So why do millions of developers reach for Python every single day? There are four big reasons.",
                                Show.of().heading("WHY EVERYONE USES IT").bullets(WHY).reveal(1)),

                        seg("First, it reads almost like plain English. There is very little strange punctuation, so it's easy to learn, and just as important, easy to read months later.",
                                Show.of().heading("WHY EVERYONE USES IT").bullets(WHY).reveal(1)),

                        seg("Second, batteries included. A huge standard library ships with Python out of the box. You can work with files, the web, dates, and math without installing a single extra thing.",
                                Show.of().heading("WHY EVERYONE USES IT").bullets(WHY).reveal(2)),

                        seg("Third, a massive community. For almost any problem you can imagine, someone has already built a library or answered the question online. You are never stuck alone.",
                                Show.of().heading("WHY EVERYONE USES IT").bullets(WHY).reveal(3)),

                        seg("And fourth, it runs everywhere. The exact same code works on Windows, on Mac, and on Linux, with no changes at all.",
                                Show.of().heading("WHY EVERYONE USES IT").bullets(WHY).reveal(4)),

                        seg("That flexibility means Python shows up almost everywhere in the real world. Let's look at what people actually build with it.",
                                Show.of().heading("WHAT YOU CAN BUILD").bullets(BUILD).reveal(1)),

                        seg("It powers websites and web apps. Instagram, Spotify, and Netflix all use Python behind the scenes to serve millions of users.",
                                Show.of().heading("WHAT YOU CAN BUILD").bullets(BUILD).reveal(1)),

                        seg("It is the number one language for data science, artificial intelligence, and machine learning. If you've heard about AI, Python is almost certainly involved.",
                                Show.of().heading("WHAT YOU CAN BUILD").bullets(BUILD).reveal(2)),

                        seg("It is perfect for automation and scripting. Renaming a thousand files, scraping a website, sending a report every morning. Python turns tedious work into a few lines of code.",
                                Show.of().heading("WHAT YOU CAN BUILD").bullets(BUILD).reveal(3)),

                        seg("You can also build games, desktop apps, and developer tools. And honestly, that list keeps going. Python fits almost anything you can imagine.",
                                Show.of().heading("WHAT YOU CAN BUILD").bullets(BUILD).reveal(5)),

                        seg("Now, how does Python actually run your code? This is worth understanding early.",
                                Show.of().heading("HOW PYTHON RUNS").define("Interpreted", "Python reads and runs your code line by line, top to bottom.")),

                        seg("Python is an interpreted language. A program called the interpreter reads your file line by line and executes it immediately. There's no slow, separate build step to wait for. You write, you run, you see the result.",
                                Show.of().heading("HOW PYTHON RUNS").define("Interpreted", "Python reads and runs your code line by line, top to bottom.")),

                        seg("Enough theory. Let's get Python on your machine. First, check whether it is already installed. Open your terminal and type python, space, dash dash version.",
                                Show.of().heading("STEP 1: CHECK PYTHON").code("python --version").highlight(1)),

                        seg("If Python is installed, it prints a version number, something like Python 3.12. If it doesn't, head to python.org, download the latest version, and run the installer. That's it.",
                                Show.of().heading("STEP 1: CHECK PYTHON").code("python --version").highlight(1).output("Python 3.12.0")),

                        seg("Now for the moment every programmer remembers. Your very first program. It is a tradition to make the computer say hello to the world. In Python, that takes exactly one line.",
                                Show.of().heading("STEP 2: HELLO, WORLD").code("print(\"Hello, World\")").highlight(1)),

                        seg("print is a built-in function. It displays whatever you put inside the parentheses. The text in quotes is called a string, just a piece of text. Run it, and Python replies: Hello, World. You are now officially coding.",
                                Show.of().heading("STEP 2: HELLO, WORLD").code("print(\"Hello, World\")").highlight(1).output("Hello, World")),

                        seg("Text is nice, but real programs need to remember things. That's what a variable is. A variable is a name that holds a value, like a labeled box you can put something into.",
                                Show.of().heading("STEP 3: VARIABLES").define("Variable", "A name that stores a value you can use later.")),

                        seg("Here we store the text Ada in a variable called name, and the number 36 in a variable called age. Notice we didn't declare any types. Python figures out that one is text and one is a number, all on its own.",
                                Show.of().heading("STEP 3: VARIABLES").code("name = \"Ada\"\nage = 36\nprint(name, age)").highlight(1, 2)),

                        seg("Then we print them both together, and Python shows: Ada, 36. Variables are the memory of your program. You'll use them in absolutely everything you write.",
                                Show.of().heading("STEP 3: VARIABLES").code("name = \"Ada\"\nage = 36\nprint(name, age)").output("Ada 36")),

                        seg("Python is also a capable calculator. It understands math right out of the box, using plain, familiar symbols.",
                                Show.of().heading("STEP 4: DOING MATH").code("x = 7\ny = 3\nprint(x + y)\nprint(x * y)").reveal(2)),

                        seg("We store seven and three, then add them, and multiply them. Plus for addition, star for multiplication. Python prints ten and twenty-one. Simple, readable, exactly what you'd expect.",
                                Show.of().heading("STEP 4: DOING MATH").code("x = 7\ny = 3\nprint(x + y)\nprint(x * y)").highlight(3, 4).output("10\n21")),

                        seg("One more essential. Comments. Any line starting with a hash is ignored by Python. Comments are notes for humans, to explain what your code does. Good code is full of them.",
                                Show.of().heading("STEP 5: COMMENTS").code("# this line is just a note\nprint(\"Python ignores comments\")").highlight(1).output("Python ignores comments")),

                        seg("So far we've been running single lines. In real projects, you save your code in a file. A Python file always ends in dot py. Let's say you saved your hello program as hello dot py.",
                                Show.of().heading("STEP 6: RUN A FILE").code("# hello.py\nprint(\"Hello, World\")").highlight(1)),

                        seg("To run it, you go to your terminal and type python, space, hello dot py. Python reads the whole file, top to bottom, and runs it. Out comes Hello, World. That is the real workflow you'll use every day.",
                                Show.of().heading("STEP 6: RUN A FILE").code("python hello.py").highlight(1).output("Hello, World")),

                        seg("And that is Python in a nutshell. Let's quickly bring it all together before you go.",
                                Show.of().heading("QUICK RECAP").bullets(RECAP).reveal(1)),

                        seg("Python is a high-level, general-purpose language, prized for being readable, batteries-included, and cross-platform. And today, you didn't just learn about it. You printed text, stored variables, and did math with real code.",
                                Show.of().heading("QUICK RECAP").bullets(RECAP).reveal(4)),

                        seg("In the next episode, we go deeper into data. Variables, numbers, text, and the core data types that every Python program is built from. If this helped, subscribe, and I'll see you in episode two.",
                                Show.of().kicker("EPISODE 2 · COMING NEXT").big("Data & Variables", "subscribe to continue the series"))));
    }
}

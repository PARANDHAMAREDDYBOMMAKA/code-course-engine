package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode07 {

    private static final String[] STDLIB = {
            "math for numbers",
            "random for chance",
            "datetime for dates",
            "os for the system",
            "json for data"
    };

    private static final String[] RECAP = {
            "Import modules to reuse code",
            "from ... import grabs one name",
            "as gives a shorter alias",
            "The standard library is huge",
            "pip installs extra packages"
    };

    public static Spec spec() {
        return new Spec(
                "py7",
                "modules-and-stdlib",
                "Modules & the Standard Library",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("You do not have to write everything yourself. Python ships with thousands of ready made tools, and today you learn how to unlock them with a single word.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 7").big("Modules &\nLibraries", "reuse code you did not write")),

                        seg("So far every program lived in one file. But real projects pull in code from other files and from Python itself. The keyword that makes that happen is import.",
                                Show.of().heading("The big idea").kicker("REUSE").define("import", "borrow code from another file")),

                        seg("Let us start with the most basic question. What actually is a module? It sounds fancy, but the definition is refreshingly simple.",
                                Show.of().heading("Definitions").kicker("MODULE").define("Module", "a file of reusable code you import")),

                        seg("People say Python comes with batteries included. That means a giant standard library ships with the language, so common tasks already have solutions waiting for you.",
                                Show.of().heading("Definitions").kicker("STANDARD LIBRARY").define("Batteries included", "tons of modules built right in")),

                        seg("Time to actually use one. The math module gives you square roots, trig, constants and more. You bring it in, then reach into it with a dot.",
                                Show.of().heading("import math").code("import math\n\nprint(math.sqrt(16))").highlight(1, 3)),

                        seg("Run that and Python computes the square root of sixteen for you. No formula, no loop, just a clean call into a tested function.",
                                Show.of().heading("import math").code("import math\n\nprint(math.sqrt(16))").output("4.0")),

                        seg("Notice the pattern. First import the module by name, then write module dot function. The dot means look inside math and find sqrt.",
                                Show.of().heading("The dot").kicker("SYNTAX").define("module.name", "reach inside a module with a dot")),

                        seg("Sometimes you only want one thing from a module. The from import form lets you pull a single name straight into your program.",
                                Show.of().heading("from math import").code("from math import pi\n\nprint(pi)").highlight(1)),

                        seg("Now pi is a plain name you can use directly, no math dot in front. Handy when you reach for the same value again and again.",
                                Show.of().heading("from math import").code("from math import pi\n\nprint(pi)").output("3.141592653589793")),

                        seg("You can also rename a module as you import it. The as keyword gives it an alias, a shorter nickname that saves typing on long names.",
                                Show.of().heading("import as").code("import math as m\n\nprint(m.floor(3.9))").highlight(1)),

                        seg("Here m is just math wearing a shorter name. This trick is everywhere in real code, especially with big data libraries.",
                                Show.of().heading("import as").code("import math as m\n\nprint(m.floor(3.9))").output("3")),

                        seg("Let us meet another favorite. The random module brings unpredictability, perfect for games, sampling and shuffling. First we import it.",
                                Show.of().heading("random").kicker("CHANCE").define("random", "generate numbers you cannot predict")),

                        seg("randint gives you a whole number between two bounds, both included. This line acts just like rolling a six sided die.",
                                Show.of().heading("random").code("import random\n\nroll = random.randint(1, 6)\nprint(roll)").highlight(3)),

                        seg("Every run can print a different value from one to six. Your output might not match mine, and that is exactly the point.",
                                Show.of().heading("random").code("import random\n\nroll = random.randint(1, 6)\nprint(roll)").output("4")),

                        seg("Working with dates and times is famously tricky, so Python hands you the datetime module to do the heavy lifting correctly.",
                                Show.of().heading("datetime").kicker("TIME").define("datetime", "work with dates and times safely")),

                        seg("date dot today asks the system for the current date and returns it as an object you can print or compare.",
                                Show.of().heading("datetime").code("import datetime\n\ntoday = datetime.date.today()\nprint(today)").highlight(3)),

                        seg("The output is a tidy year, month, day string. Yours will show whatever day you run it, always in that clean format.",
                                Show.of().heading("datetime").code("import datetime\n\ntoday = datetime.date.today()\nprint(today)").output("2026-07-01")),

                        seg("The os module is your bridge to the operating system. It lets you inspect folders, paths and environment details from inside Python.",
                                Show.of().heading("os").kicker("SYSTEM").define("os", "talk to the operating system")),

                        seg("getcwd stands for get current working directory. It tells you which folder your program is running from right now.",
                                Show.of().heading("os").code("import os\n\nprint(os.getcwd())").highlight(3)),

                        seg("The result is the full path to your current folder. It varies by machine, but the call is always the same.",
                                Show.of().heading("os").code("import os\n\nprint(os.getcwd())").output("/home/you/project")),

                        seg("You have now touched several modules. Let us line up a quick tour of the most useful ones, so you know where to look next time.",
                                Show.of().heading("Handy modules").bullets(STDLIB).reveal(1)),

                        seg("math covers numbers, roots, rounding and constants. Whenever a calculation feels beyond basic operators, check math first.",
                                Show.of().heading("Handy modules").bullets(STDLIB).reveal(2)),

                        seg("random handles anything involving chance, from picking a value to shuffling a list into a fresh order.",
                                Show.of().heading("Handy modules").bullets(STDLIB).reveal(3)),

                        seg("datetime manages dates, times and the math between them, so you never reinvent a calendar by hand.",
                                Show.of().heading("Handy modules").bullets(STDLIB).reveal(4)),

                        seg("os and json round it out. os reaches the system, and json converts data to and from that text format the whole web speaks.",
                                Show.of().heading("Handy modules").bullets(STDLIB).reveal(5)),

                        seg("The standard library is enormous, yet even it cannot hold everything. That is where the wider community steps in.",
                                Show.of().heading("Beyond the standard library").kicker("PACKAGES").define("Third-party package", "code others wrote and shared")),

                        seg("Those shared packages live on PyPI, the Python Package Index. It is a public warehouse holding an astonishing number of projects.",
                                Show.of().heading("Beyond the standard library").kicker("PYPI").define("PyPI", "500k+ packages ready to install")),

                        seg("To grab one, you use pip, Python's package installer. You run it in your terminal, not inside a Python file.",
                                Show.of().heading("Installing").kicker("TOOL").define("pip", "download and install packages")),

                        seg("Here is the classic example. requests is a beloved package for talking to the web. This one terminal command fetches and installs it.",
                                Show.of().heading("pip install").code("pip install requests").highlight(1)),

                        seg("pip downloads the package and its dependencies, then confirms with a success line. Once you see this, requests is ready to import.",
                                Show.of().heading("pip install").code("pip install requests").output("Successfully installed requests")),

                        seg("Now the installed package behaves just like a built in one. You import it by name and use its functions with the same dot syntax.",
                                Show.of().heading("Using requests").code("import requests\n\nr = requests.get(url)\nprint(r.status_code)").highlight(1)),

                        seg("get fetches a web page, and status code reports how it went. Two hundred is the friendly signal that everything worked.",
                                Show.of().heading("Using requests").code("import requests\n\nr = requests.get(url)\nprint(r.status_code)").output("200")),

                        seg("That is the whole workflow. Install with pip once, import in your code, and suddenly powerful tools written by experts are yours to use.",
                                Show.of().heading("The workflow").kicker("REMEMBER").define("Install then import", "pip once, import every run")),

                        seg("Let us pull the key ideas together before you go. Here is everything from this episode in one glance.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(1)),

                        seg("Import brings reusable code into your program so you never rewrite what already exists.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(2)),

                        seg("The from import form pulls a single name, and as gives any module a shorter alias.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(3)),

                        seg("The standard library ships with Python and covers a huge range of everyday tasks for free.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(4)),

                        seg("And when you need more, pip installs packages from PyPI, opening the door to the entire community.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(5)),

                        seg("You can now stand on the shoulders of thousands of developers. Next time we tackle reading files and handling errors gracefully, so your programs survive the real world.",
                                Show.of().kicker("EPISODE 8 · COMING NEXT").big("Files &\nError Handling", "subscribe to continue"))));
    }
}

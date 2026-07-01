package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode10 {

    private static final String[] RECAP = {
            "Syntax and variables",
            "Collections that hold data",
            "Control flow and loops",
            "Functions that reuse logic",
            "Files, errors and OOP"
    };

    private static final String[] DOMAINS = {
            "Automation of boring tasks",
            "Data science and AI",
            "Web apps and servers",
            "Quick everyday scripting"
    };

    private static final String[] PRACTICE = {
            "Build small projects",
            "Read other people's code",
            "Solve one challenge a day",
            "Read the official docs"
    };

    public static Spec spec() {
        return new Spec(
                "py10",
                "real-world-python",
                "Real-World Python",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("You made it to the finale. Take a second to feel that, because the person who started episode one could not do what you can do right now.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 10").big("Real-World\nPython", "put your new skills to work")),

                        seg("Today is a celebration and a launchpad. We will recap the whole journey, then see exactly how real people use Python to solve real problems every single day.",
                                Show.of().heading("The finale").kicker("WHERE WE ARE GOING").define("Real-world Python", "turning skills into finished projects")),

                        seg("Before we build, let us look back at how far you have come. This is the full toolkit you picked up across the series.",
                                Show.of().heading("The journey").bullets(RECAP).reveal(1)),

                        seg("It started with syntax and variables, the alphabet of the language, so you could store values and give them names.",
                                Show.of().heading("The journey").bullets(RECAP).reveal(2)),

                        seg("Then came collections, lists and dictionaries that let one variable hold many pieces of data at once.",
                                Show.of().heading("The journey").bullets(RECAP).reveal(3)),

                        seg("Control flow taught your code to make decisions and repeat work with if statements and loops.",
                                Show.of().heading("The journey").bullets(RECAP).reveal(4)),

                        seg("Functions let you package logic and reuse it, and finally files, error handling and objects made your programs sturdy and organized.",
                                Show.of().heading("The journey").bullets(RECAP).reveal(5)),

                        seg("That is a serious foundation. So where does all of it actually shine in the wild? Python lives in a few huge domains.",
                                Show.of().heading("Where Python shines").bullets(DOMAINS).reveal(1)),

                        seg("First, automation. Any repetitive task on your computer, from renaming files to sending reports, Python can do it for you while you sip coffee.",
                                Show.of().heading("Where Python shines").bullets(DOMAINS).reveal(2)),

                        seg("Second, data and AI. Python is the language of data science and machine learning, the engine behind the tools shaping our world.",
                                Show.of().heading("Where Python shines").bullets(DOMAINS).reveal(3)),

                        seg("Third, the web. Frameworks let Python power websites, servers and APIs that millions of people use without ever knowing.",
                                Show.of().heading("Where Python shines").bullets(DOMAINS).reveal(4)),

                        seg("And fourth, plain scripting. Little programs that glue tools together and save you time. Let us make each of these concrete with a real use case.",
                                Show.of().heading("Where Python shines").bullets(DOMAINS).reveal(5)),

                        seg("Use case one is automation. Imagine a folder full of files you need to touch one by one. That is tedious for a human and trivial for Python.",
                                Show.of().heading("Use case 1: automation").kicker("AUTOMATION").define("Automation", "letting code do repetitive work for you")),

                        seg("With the os module you can list every file in a folder, then loop over them and act on each name automatically.",
                                Show.of().heading("List a folder").code("import os\n\nfiles = os.listdir(\".\")\nfor name in files:\n    print(name)").highlight(3, 4, 5)),

                        seg("Run it and Python prints every file in the current folder, one per line. Now that same loop could rename or move them instead.",
                                Show.of().heading("List a folder").code("import os\n\nfiles = os.listdir(\".\")\nfor name in files:\n    print(name)").output("notes.txt\ndata.csv\nphoto.png")),

                        seg("Here is a tiny automation script that greets a whole list of names. Swap the list for real data and you have a batch report generator.",
                                Show.of().heading("A tiny script").code("names = [\"Ada\", \"Alan\"]\n\nfor n in names:\n    print(\"Hi \" + n)").highlight(3, 4)),

                        seg("Two names in, two friendly lines out. Scale that list to a thousand and Python does not blink. That is the power of a simple loop.",
                                Show.of().heading("A tiny script").code("names = [\"Ada\", \"Alan\"]\n\nfor n in names:\n    print(\"Hi \" + n)").output("Hi Ada\nHi Alan")),

                        seg("Use case two is data. Say you have a list of numbers and want the average. Python's built in functions make that a one liner of clear math.",
                                Show.of().heading("Use case 2: data").kicker("DATA").define("Analyze data", "turn raw numbers into an answer")),

                        seg("sum adds them all, len counts them, and dividing gives the average. max even hands you the single largest value for free.",
                                Show.of().heading("Find the average").code("nums = [4, 8, 15, 16]\n\navg = sum(nums) / len(nums)\nprint(avg)\nprint(max(nums))").highlight(3)),

                        seg("The program reports the average and the highest number instantly. Feed it sales, scores or temperatures and the code never changes.",
                                Show.of().heading("Find the average").code("nums = [4, 8, 15, 16]\n\navg = sum(nums) / len(nums)\nprint(avg)\nprint(max(nums))").output("10.75\n16")),

                        seg("Use case three is the web. With the requests package your code can reach out and fetch any page on the internet in just a few lines.",
                                Show.of().heading("Use case 3: web").kicker("WEB").define("HTTP request", "asking a server for a page or data")),

                        seg("You call get with a web address, then check the status code. Two hundred is the internet's way of saying everything went fine.",
                                Show.of().heading("Fetch a page").code("import requests\n\nr = requests.get(url)\nprint(r.status_code)").highlight(3, 4)),

                        seg("A clean two hundred comes back, and now r holds the whole page ready to read. That is the doorway to working with live data.",
                                Show.of().heading("Fetch a page").code("import requests\n\nr = requests.get(url)\nprint(r.status_code)").output("200")),

                        seg("Use case four is building something interactive. Real programs talk to people, and input lets your code pause and listen for an answer.",
                                Show.of().heading("Use case 4: interactive").kicker("INTERACTIVE").define("input()", "read what the user types in")),

                        seg("This little loop keeps asking for a name until you type quit, greeting you each time. It is the heart of any interactive tool.",
                                Show.of().heading("A tiny chat").code("while True:\n    name = input(\"You: \")\n    if name == \"quit\":\n        break\n    print(\"Hi \" + name)").highlight(1, 3, 4)),

                        seg("Type a couple of names, then quit, and the conversation ends cleanly. You just built a program that responds to a human in real time.",
                                Show.of().heading("A tiny chat").code("while True:\n    name = input(\"You: \")\n    if name == \"quit\":\n        break\n    print(\"Hi \" + name)").output("You: Sam\nHi Sam\nYou: quit")),

                        seg("Four use cases, four different worlds, all unlocked by the same fundamentals you already know. So how do you keep growing from here?",
                                Show.of().heading("Keep learning").bullets(PRACTICE).reveal(1)),

                        seg("Build small projects. Pick something you actually want, a budget tracker or a game, and finish it. Nothing teaches like shipping.",
                                Show.of().heading("Keep learning").bullets(PRACTICE).reveal(2)),

                        seg("Read other people's code on open source projects. Seeing how experienced developers solve problems will level you up fast.",
                                Show.of().heading("Keep learning").bullets(PRACTICE).reveal(3)),

                        seg("Solve one small challenge a day. Consistency beats intensity, and a daily habit compounds into real skill over months.",
                                Show.of().heading("Keep learning").bullets(PRACTICE).reveal(4)),

                        seg("And when you get stuck, read the official docs. Learning to find answers yourself is the single most valuable skill a programmer owns.",
                                Show.of().heading("Keep learning").bullets(PRACTICE).reveal(5)),

                        seg("Think about it. Ten episodes ago, a blank file was intimidating. Now you write loops, functions and classes, and you fetch data from the web.",
                                Show.of().heading("Look how far").kicker("YOU DID THIS").define("Zero to real Python", "you write working code now")),

                        seg("You did not just watch, you learned a real, professional language used by companies around the globe. That is genuinely something to be proud of.",
                                Show.of().heading("The truth").kicker("REMEMBER").define("You are a programmer", "keep the momentum going")),

                        seg("The best part is this is only the beginning. Every big project you will ever build starts with the exact fundamentals you now hold in your hands.",
                                Show.of().heading("The beginning").kicker("WHAT IS NEXT").define("Your next project", "the one you start today")),

                        seg("So go build something. Break it, fix it, and build it again. Thank you for spending this journey with me, and I cannot wait to see what you make.",
                                Show.of().kicker("THE SERIES · COMPLETE").big("You can\ncode now", "keep building — thank you"))));
    }
}

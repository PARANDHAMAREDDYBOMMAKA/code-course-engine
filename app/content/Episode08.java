package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode08 {

    private static final String[] MODES = {
            "\"r\" reads an existing file",
            "\"w\" writes and overwrites",
            "\"a\" appends to the end",
            "with auto-closes the file"
    };

    private static final String[] RECAP = {
            "open() with a mode reads or writes",
            "with closes files for you",
            "read whole files or loop lines",
            "try and except catch errors",
            "finally always runs at the end"
    };

    public static Spec spec() {
        return new Spec(
                "py8",
                "files-and-errors",
                "Files & Error Handling",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("Your program runs, prints something, then quits and everything is gone. What if you want your data to actually stick around? Today we make Python remember.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 8").big("Files &\nError Handling", "save data and survive crashes")),
                        seg("In this episode you'll learn to write files, read them back, and handle errors so a small mistake doesn't crash your whole program. Let's dive in.",
                                Show.of().kicker("WHAT'S INSIDE").big("Files &\nErrors", "read, write, and stay safe")),

                        seg("First, why do files even matter? Everything you stored in variables lives only while your program runs. The moment it ends, that memory is wiped clean.",
                                Show.of().heading("Why files matter").define("A file", "data saved to disk that survives after your program ends")),
                        seg("Files fix that. They let you save data to disk so the next time you run your program, it can load everything right back and keep going.",
                                Show.of().kicker("The big idea").define("Persistence", "keeping data around between separate runs of a program")),

                        seg("Let's write our first file. We use the open function with the file name and a mode. The mode \"w\" means write. Then we call write to put text inside.",
                                Show.of().heading("Writing a file")
                                        .code("with open(\"notes.txt\", \"w\") as f:\n    f.write(\"Hello\")")
                                        .highlight(1)),
                        seg("That block creates notes.txt and puts the word Hello inside it. If the file already existed, write mode wipes it first and starts fresh.",
                                Show.of().heading("Writing a file")
                                        .code("with open(\"notes.txt\", \"w\") as f:\n    f.write(\"Hello\")")
                                        .output("notes.txt now contains:\nHello")),
                        seg("Notice that odd word: with. It looks strange, but it's doing something really helpful for us behind the scenes. Let me explain why we always use it.",
                                Show.of().kicker("That word again").define("with", "opens a file and guarantees it gets closed for you")),
                        seg("Every open file needs to be closed, or your data might not fully save. The with statement closes it automatically when the block ends, even if something breaks.",
                                Show.of().heading("Why with wins").define("Auto-close", "with releases the file the moment its block finishes")),

                        seg("Now let's read that file back. We open it in mode \"r\" for read, then call read to grab the whole contents as one string, and print it out.",
                                Show.of().heading("Reading a file")
                                        .code("with open(\"notes.txt\", \"r\") as f:\n    text = f.read()\nprint(text)")
                                        .highlight(2)),
                        seg("Run it and Python prints exactly what we saved earlier. The read method pulls everything from the file into a single string in one shot.",
                                Show.of().heading("Reading a file")
                                        .code("with open(\"notes.txt\", \"r\") as f:\n    text = f.read()\nprint(text)")
                                        .output("Hello")),

                        seg("Reading everything at once is fine for small files. But often you want one line at a time. Good news: you can loop directly over the file object.",
                                Show.of().heading("Reading line by line")
                                        .code("with open(\"notes.txt\") as f:\n    for line in f:\n        print(line.strip())")
                                        .highlight(2)),
                        seg("Each trip through the loop hands you one line. We use strip to remove the trailing newline so our output stays clean and tidy.",
                                Show.of().heading("Reading line by line")
                                        .code("with open(\"notes.txt\") as f:\n    for line in f:\n        print(line.strip())")
                                        .output("Hello")),

                        seg("Write mode erases what was there. But what if you just want to add to the end? That's append mode, written as \"a\". It keeps the old content safe.",
                                Show.of().heading("Appending")
                                        .code("with open(\"notes.txt\", \"a\") as f:\n    f.write(\"\\nBye\")")
                                        .highlight(1)),
                        seg("This adds a new line saying Bye right after Hello, without touching what was already there. Append is perfect for logs and running lists.",
                                Show.of().heading("Appending")
                                        .code("with open(\"notes.txt\", \"a\") as f:\n    f.write(\"\\nBye\")")
                                        .output("Hello\nBye")),

                        seg("Let's collect the modes so far. Three little letters do most of the work, and with wraps around all of them to keep things safe.",
                                Show.of().heading("File modes").bullets(MODES).reveal(1)),
                        seg("The letter r opens a file for reading. It expects the file to already exist, and it won't let you change anything.",
                                Show.of().heading("File modes").bullets(MODES).reveal(2)),
                        seg("The letter w writes. It creates the file if needed and overwrites it completely if it already exists, so use it carefully.",
                                Show.of().heading("File modes").bullets(MODES).reveal(3)),
                        seg("The letter a appends, adding to the end without erasing. And no matter which mode you pick, wrap it in with so the file always closes.",
                                Show.of().heading("File modes").bullets(MODES).reveal(4)),

                        seg("Now for the second half: errors. Sometimes Python hits something it can't handle, like turning the word abc into a number. When that happens, it raises an exception.",
                                Show.of().heading("What is an error?").define("An exception", "an event that interrupts your program when something goes wrong")),
                        seg("Watch what happens when we try to convert bad text to an integer. Python stops everything and complains loudly with a ValueError.",
                                Show.of().heading("A crash")
                                        .code("number = int(\"abc\")\nprint(number)")
                                        .highlight(1)),
                        seg("The whole program halts right there. Nothing after that line runs. An uncaught exception is like an emergency brake slamming on your code.",
                                Show.of().heading("A crash")
                                        .code("number = int(\"abc\")\nprint(number)")
                                        .output("ValueError: invalid literal\nfor int() with base 10")),

                        seg("We don't have to let a crash win. We can wrap risky code in a try block. If it fails, Python jumps to the except block instead of stopping.",
                                Show.of().heading("try / except")
                                        .code("try:\n    n = int(\"abc\")\nexcept:\n    print(\"Not a number\")")
                                        .highlight(3)),
                        seg("Now instead of crashing, our program calmly prints a message and keeps running. The error was caught and handled gracefully.",
                                Show.of().heading("try / except")
                                        .code("try:\n    n = int(\"abc\")\nexcept:\n    print(\"Not a number\")")
                                        .output("Not a number")),

                        seg("A bare except catches everything, which can hide bugs. It's better to name the exact error you expect, like ValueError, so real surprises still surface.",
                                Show.of().heading("Be specific")
                                        .code("try:\n    n = int(\"abc\")\nexcept ValueError:\n    print(\"Bad input\")")
                                        .highlight(3)),
                        seg("Here we only catch ValueError. If a totally different error showed up, Python would still raise it, which is exactly what we want during debugging.",
                                Show.of().heading("Be specific")
                                        .code("try:\n    n = int(\"abc\")\nexcept ValueError:\n    print(\"Bad input\")")
                                        .output("Bad input")),

                        seg("There are two more helpers. An else block runs when no error happened, and a finally block runs no matter what, error or not.",
                                Show.of().heading("else and finally")
                                        .code("try:\n    n = int(\"5\")\nexcept ValueError:\n    print(\"bad\")\nelse:\n    print(\"got\", n)\nfinally:\n    print(\"done\")")
                                        .highlight(7)),
                        seg("Since 5 converts fine, the except is skipped, else prints the value, and finally always prints done. Use finally for cleanup that must happen every time.",
                                Show.of().heading("else and finally")
                                        .code("try:\n    n = int(\"5\")\nexcept ValueError:\n    print(\"bad\")\nelse:\n    print(\"got\", n)\nfinally:\n    print(\"done\")")
                                        .output("got 5\ndone")),

                        seg("Let's combine files and errors in one practical example. We try to open a file that might not exist, and catch the FileNotFoundError if it's missing.",
                                Show.of().heading("Files meet errors")
                                        .code("try:\n    with open(\"data.txt\") as f:\n        print(f.read())\nexcept FileNotFoundError:\n    print(\"No file yet\")")
                                        .highlight(4)),
                        seg("If data.txt isn't there, instead of an ugly crash, the user sees a friendly note. This is how real programs stay calm when things go wrong.",
                                Show.of().heading("Files meet errors")
                                        .code("try:\n    with open(\"data.txt\") as f:\n        print(f.read())\nexcept FileNotFoundError:\n    print(\"No file yet\")")
                                        .output("No file yet")),
                        seg("Combining these two ideas makes your programs feel professional. They remember data across runs and they recover politely when something unexpected happens.",
                                Show.of().kicker("Putting it together").define("Robust code", "code that saves its work and handles problems without crashing")),

                        seg("Let's recap everything you picked up today. That's a big toolkit, and it's all core to writing real, reliable Python programs.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(1)),
                        seg("You learned to open files with a mode to read or write them, and to save data that outlives a single run.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(2)),
                        seg("You saw why with is your best friend: it closes files automatically so you never have to remember.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(3)),
                        seg("You can read a whole file at once or loop through it line by line, whichever fits the job.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(4)),
                        seg("And you learned to catch errors with try and except, plus finally for cleanup that always runs. Nicely done.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(5)),

                        seg("You now have the tools to build programs that remember and survive mistakes. Next time we level up to organizing code with objects and classes. Subscribe so you don't miss it.",
                                Show.of().kicker("EPISODE 9 · COMING NEXT").big("Object-Oriented\nPython", "subscribe to continue"))));
    }
}

package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode06 {

    private static final String[] RECAP = {
            "def defines a function",
            "parameters take input",
            "return gives output",
            "defaults and keywords help",
            "lambda for tiny functions"
    };

    public static Spec spec() {
        return new Spec(
                "py6",
                "functions",
                "Functions",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("What if you could write a piece of code once and reuse it forever, anywhere in your program? That is the superpower of functions, and today you finally unlock it.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 6").big("Functions", "write once, reuse everywhere")),

                        seg("So far your code has run top to bottom in one long stream. Functions let you package a chunk of that logic, give it a name, and call it whenever you need it.",
                                Show.of().kicker("THE BIG IDEA").define("Function", "a reusable block of code that does one job")),

                        seg("Why bother? Imagine copying the same ten lines into five different places. If you find a bug, you now have to fix it five times. Functions solve exactly that problem.",
                                Show.of().kicker("WHY IT MATTERS").define("DRY", "Do not Repeat Yourself: write logic once")),

                        seg("Let us build one. You start with the keyword def, then a name, then parentheses and a colon. The indented lines below make up the body of the function.",
                                Show.of().heading("Defining a function").code("def greet():\n    print(\"Hi\")").reveal(1)),

                        seg("Here is the full definition. Notice that nothing prints yet. Defining a function only teaches Python the recipe. It does not actually cook the meal until you ask.",
                                Show.of().heading("Defining a function").code("def greet():\n    print(\"Hi\")").highlight(1)),

                        seg("To run it, you call it by writing its name followed by parentheses. Now Python jumps into the body, runs it, and you finally see the greeting appear.",
                                Show.of().heading("Calling a function").code("def greet():\n    print(\"Hi\")\n\ngreet()").highlight(4).output("Hi")),

                        seg("Right now greet always says the same thing. To make it flexible, we give it a parameter, a placeholder name in the parentheses that the function can use inside its body.",
                                Show.of().heading("Parameters").code("def greet(name):\n    print(\"Hi \" + name)").highlight(1)),

                        seg("When you call it, you pass an argument, the real value that fills that placeholder. Here I pass the string Ada, and it slots right into the name spot.",
                                Show.of().heading("Passing an argument").code("def greet(name):\n    print(\"Hi \" + name)\n\ngreet(\"Ada\")").output("Hi Ada")),

                        seg("The words parameter and argument are related. The parameter is the name in the definition. The argument is the actual value you hand over when you call.",
                                Show.of().kicker("QUICK NOTE").define("Argument", "the real value passed into a parameter")),

                        seg("A function can take more than one parameter. Just separate them with commas. Here add accepts two numbers, a and b, and works with both of them inside.",
                                Show.of().heading("Multiple parameters").code("def add(a, b):\n    print(a + b)").highlight(1)),

                        seg("When you call it, the arguments line up in order. The first goes to a, the second goes to b. So add of five and three prints eight.",
                                Show.of().heading("Multiple parameters").code("def add(a, b):\n    print(a + b)\n\nadd(5, 3)").output("8")),

                        seg("So far our functions only print. But often you want a function to hand a value back so you can use it later. For that, we need the return keyword.",
                                Show.of().kicker("KEY CONCEPT").define("return", "sends a value back to the caller")),

                        seg("Look closely at the difference. Printing just shows text on the screen and then it is gone. Return actually sends a value back that the rest of your code can grab.",
                                Show.of().heading("return vs print").code("def add(a, b):\n    return a + b").highlight(2)),

                        seg("When a function returns a value, calling it produces that value right where you wrote the call. So we can print the result of add directly like this.",
                                Show.of().heading("Using return").code("def add(a, b):\n    return a + b\n\nprint(add(5, 3))").output("8")),

                        seg("The real power shows when you capture that returned value in a variable. Here total holds whatever add gives back, and now you can reuse it as many times as you like.",
                                Show.of().heading("Storing the result").code("def add(a, b):\n    return a + b\n\ntotal = add(4, 6)\nprint(total)").highlight(4).output("10")),

                        seg("Because total is just a number now, you can keep working with it. Multiply it, compare it, pass it into another function. The returned value behaves like any ordinary value.",
                                Show.of().heading("It is a real value").code("total = add(4, 6)\nprint(total * 2)").output("20")),

                        seg("Sometimes you want a parameter to have a fallback. Default values let you set that. If the caller skips the argument, Python uses the default you provided instead.",
                                Show.of().heading("Default values").code("def greet(name=\"friend\"):\n    print(\"Hi \" + name)").highlight(1)),

                        seg("Watch both calls. When I pass Ada, it uses Ada. When I call greet with nothing, it quietly falls back to friend. That is the default doing its job.",
                                Show.of().heading("Default values").code("greet(\"Ada\")\ngreet()").output("Hi Ada\nHi friend")),

                        seg("As functions grow more parameters, remembering the order gets tricky. Keyword arguments fix that. You name each argument as you pass it, so the order no longer matters.",
                                Show.of().heading("Keyword arguments").code("def describe(name, age):\n    print(name, age)").highlight(1)),

                        seg("Here I pass them by name, age first and name second, yet Python still matches them correctly because I labeled each one. Clear, readable, and impossible to mix up.",
                                Show.of().heading("Keyword arguments").code("describe(age=30, name=\"Ada\")").output("Ada 30")),

                        seg("Now a subtle but important idea, scope. A variable created inside a function lives only inside that function. The outside world simply cannot see it.",
                                Show.of().kicker("SCOPE").define("Local variable", "exists only inside its own function")),

                        seg("See the problem here. The variable secret is born inside show, so trying to print it outside raises an error. Python has no idea what secret means out there.",
                                Show.of().heading("Local stays local").code("def show():\n    secret = 42\n\nshow()\nprint(secret)").highlight(5)),

                        seg("Variables defined outside any function are global. Those can be read from inside a function. So this message, created at the top level, is visible when show runs.",
                                Show.of().heading("Global is visible").code("message = \"hello\"\n\ndef show():\n    print(message)\n\nshow()").output("hello")),

                        seg("Keeping variables local is actually a feature, not a limitation. It means each function has its own private workspace, so functions cannot accidentally clobber each other's data.",
                                Show.of().kicker("WHY SCOPE HELPS").define("Isolation", "each function keeps its own private data")),

                        seg("Sometimes a function is so tiny that def feels like overkill. For those, Python offers lambda, a way to write a small one-line function without giving it a full definition.",
                                Show.of().kicker("SHORTCUT").define("Lambda", "a tiny anonymous one-line function")),

                        seg("You write lambda, then the parameters, a colon, and a single expression. That expression is automatically returned. Here square takes x and gives back x times x.",
                                Show.of().heading("Lambda syntax").code("square = lambda x: x * x\nprint(square(5))").output("25")),

                        seg("A lambda can take several parameters too, just separate them with commas. This one adds two numbers in a single compact line, no def and no return keyword needed.",
                                Show.of().heading("Lambda with two args").code("add = lambda a, b: a + b\nprint(add(3, 4))").output("7")),

                        seg("Reach for lambda only when the logic is truly small and simple. For anything longer or reused a lot, a proper def with a clear name will always read better.",
                                Show.of().kicker("RULE OF THUMB").define("When to lambda", "only for short, throwaway logic")),

                        seg("You have covered a huge amount today, so let us tie it all together. These five ideas are the heart of every function you will ever write in Python.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(1)),

                        seg("First, def defines a function, packaging reusable logic under a name you choose. Second, parameters let that function take input so it can work on different values.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(2)),

                        seg("Third, return hands a value back out so the rest of your code can use it. Fourth, default values and keyword arguments make your functions flexible and easy to call.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(4)),

                        seg("And fifth, lambda gives you a quick way to write those tiny one-line helpers. Master these and you can structure programs of any size with confidence.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(5)),

                        seg("Functions let you organize your own code beautifully. But you do not have to build everything yourself. Next time we explore the treasure chest of ready-made tools Python already gives you.",
                                Show.of().kicker("EPISODE 7 · COMING NEXT").big("Modules &\nLibraries", "subscribe to continue"))));
    }
}

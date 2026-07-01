package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode09 {

    private static final String[] RECAP = {
            "class = the blueprint",
            "object = an instance of it",
            "__init__ sets up attributes",
            "methods add behavior",
            "inheritance reuses code"
    };

    public static Spec spec() {
        return new Spec(
                "py9",
                "oop",
                "Object-Oriented Python",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("What if your code could model real things, like a dog, a bank account, or a player, each with its own data and its own actions? That is object-oriented programming, and today it clicks.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 9").big("Object-Oriented\nPython", "classes and objects made simple")),

                        seg("So far we have used variables and functions on their own. Object-oriented programming lets us bundle related data and behavior together into one neat package.",
                                Show.of().kicker("THE BIG IDEA").define("OOP",
                                        "modeling real-world things as objects that bundle data plus behavior")),

                        seg("Think of it like describing the world. A dog has a name and an age, and it can bark. OOP lets us capture both the what and the can-do in a single unit.",
                                Show.of().heading("Why it matters").bullets(
                                        "group data with the code that uses it",
                                        "model real things naturally",
                                        "reuse and extend without copy-paste").reveal(1)),

                        seg("Grouping data with its behavior keeps big programs organized.",
                                Show.of().heading("Why it matters").bullets(
                                        "group data with the code that uses it",
                                        "model real things naturally",
                                        "reuse and extend without copy-paste").reveal(2)),

                        seg("And once you have a design, you can build on it instead of rewriting it. Let us start with the two words at the heart of it all.",
                                Show.of().heading("Why it matters").bullets(
                                        "group data with the code that uses it",
                                        "model real things naturally",
                                        "reuse and extend without copy-paste").reveal(3)),

                        seg("First key idea. A class is a blueprint that describes what something is and what it can do. An object is an actual thing built from that blueprint.",
                                Show.of().kicker("KEY DISTINCTION").define("class vs object",
                                        "a class is a blueprint; an object is a thing built from it")),

                        seg("Picture a cookie cutter and cookies. The cutter is the class, one shape that defines the outline. Each cookie you stamp out is an object, its own real item.",
                                Show.of().heading("The analogy").bullets(
                                        "class = the cookie cutter",
                                        "object = each cookie made",
                                        "one class, many objects").reveal(1)),

                        seg("From a single class you can make as many objects as you like.",
                                Show.of().heading("The analogy").bullets(
                                        "class = the cookie cutter",
                                        "object = each cookie made",
                                        "one class, many objects").reveal(3)),

                        seg("Let us write our first class. We use the class keyword, a capitalized name, and a colon. For now the body just says pass, meaning empty.",
                                Show.of().heading("Defining a class").code(
                                        "class Dog:\n    pass").highlight(1)),

                        seg("That is a valid class already, but an empty one is boring. We want each dog to carry its own data, like a name. For that we need a special setup method.",
                                Show.of().heading("Defining a class").code(
                                        "class Dog:\n    pass").highlight(2)),

                        seg("Meet __init__, the constructor. Python calls it automatically whenever you create a new object, and its job is to set up that object's starting attributes.",
                                Show.of().kicker("THE CONSTRUCTOR").define("__init__",
                                        "a setup method that runs when a new object is created")),

                        seg("Here it is. The first parameter, self, is the object being built. We take a name and store it on the object with self dot name equals name.",
                                Show.of().heading("Init and attributes").code(
                                        "class Dog:\n    def __init__(self, name):\n        self.name = name").highlight(2)),

                        seg("That line, self dot name equals name, saves the value onto this specific dog. Attributes are just variables that live inside an object.",
                                Show.of().heading("Init and attributes").code(
                                        "class Dog:\n    def __init__(self, name):\n        self.name = name").highlight(3)),

                        seg("Now let us actually build one. We call the class like a function, passing Rex. Python creates the object and runs __init__ for us behind the scenes.",
                                Show.of().heading("Creating an instance").code(
                                        "d = Dog(\"Rex\")\nprint(d.name)").highlight(1)),

                        seg("Then we read the attribute back with dot notation, d dot name. Run it, and the dog's name prints out.",
                                Show.of().heading("Creating an instance").code(
                                        "d = Dog(\"Rex\")\nprint(d.name)").highlight(2)),

                        seg("There is our first object, holding its own data.",
                                Show.of().heading("Creating an instance").code(
                                        "d = Dog(\"Rex\")\nprint(d.name)").output("Rex")),

                        seg("Objects should do things too, not just hold data. A function defined inside a class is called a method. Here we add a bark method.",
                                Show.of().heading("Adding methods").code(
                                        "class Dog:\n    def bark(self):\n        print(\"Woof\")").highlight(2)),

                        seg("Notice methods also take self as their first parameter. That is how a method knows which object it is working on. We call it with d dot bark.",
                                Show.of().heading("Adding methods").code(
                                        "d = Dog()\nd.bark()").output("Woof")),

                        seg("You keep seeing self everywhere, so let us pin it down. Self refers to the specific object the method is acting on, right now, this one.",
                                Show.of().kicker("THE MYSTERY WORD").define("self",
                                        "a reference to the specific object the method runs on")),

                        seg("When you write d dot bark, Python quietly passes d in as self. That is why you never type self yourself when calling, only when defining.",
                                Show.of().heading("Understanding self").bullets(
                                        "self is the current object",
                                        "always the first parameter",
                                        "Python passes it for you").reveal(1)),

                        seg("It is always the first parameter in a method definition.",
                                Show.of().heading("Understanding self").bullets(
                                        "self is the current object",
                                        "always the first parameter",
                                        "Python passes it for you").reveal(2)),

                        seg("And you never pass it manually when you call the method. Python handles that automatically.",
                                Show.of().heading("Understanding self").bullets(
                                        "self is the current object",
                                        "always the first parameter",
                                        "Python passes it for you").reveal(3)),

                        seg("Let us combine everything into a fuller class. This Dog stores a name and an age, and it has a method that describes itself using both attributes.",
                                Show.of().heading("A fuller class").code(
                                        "class Dog:\n    def __init__(self, n, a):\n        self.name = n\n        self.age = a").highlight(3, 4)),

                        seg("Now we add a describe method that reads both attributes through self and prints a friendly sentence about this dog.",
                                Show.of().heading("A fuller class").code(
                                        "    def describe(self):\n        print(self.name,\n              self.age)").highlight(1)),

                        seg("We build a dog with a name and an age, then call describe. Both stored values come right back out.",
                                Show.of().heading("A fuller class").code(
                                        "d = Dog(\"Rex\", 3)\nd.describe()").output("Rex 3")),

                        seg("Now the feature that makes OOP powerful. Inheritance lets a new class reuse everything from an existing one, then add or change just what it needs.",
                                Show.of().kicker("REUSING CODE").define("inheritance",
                                        "a child class reuses the attributes and methods of a parent")),

                        seg("We write class Puppy in parentheses Dog, which means Puppy is a Dog. It automatically gets the name attribute and the bark method for free.",
                                Show.of().heading("Inheritance in code").code(
                                        "class Puppy(Dog):\n    def play(self):\n        print(\"Zoom\")").highlight(1)),

                        seg("Then we add something new, a play method, that only puppies have. A puppy can now bark like any dog and also play.",
                                Show.of().heading("Inheritance in code").code(
                                        "p = Puppy(\"Rex\")\np.bark()\np.play()").output("Woof\nZoom")),

                        seg("Sometimes a child should behave differently. Overriding means redefining a parent method in the child, so the child's version wins.",
                                Show.of().kicker("CHANGING BEHAVIOR").define("overriding",
                                        "a child redefines a parent method to change its behavior")),

                        seg("Here Puppy defines its own bark. Same method name as the parent, but a softer sound. The child's version replaces the parent's for puppies.",
                                Show.of().heading("Overriding a method").code(
                                        "class Puppy(Dog):\n    def bark(self):\n        print(\"Yip\")").highlight(2, 3)),

                        seg("Now when a puppy barks, we get the new sound, while a plain dog still says Woof. Same name, different behavior per class.",
                                Show.of().heading("Overriding a method").code(
                                        "p = Puppy(\"Rex\")\np.bark()").output("Yip")),

                        seg("One more handy trick. Define a __str__ method, and Python uses it whenever you print the object, giving you a clean, readable result.",
                                Show.of().heading("Friendly printing").code(
                                        "class Dog:\n    def __str__(self):\n        return \"Dog!\"").highlight(2, 3)),

                        seg("Without __str__ you get an ugly memory address. With it, printing the object shows exactly the text you chose.",
                                Show.of().heading("Friendly printing").code(
                                        "d = Dog()\nprint(d)").output("Dog!")),

                        seg("Let us lock it all in. A class is the blueprint that describes a kind of thing.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(1)),

                        seg("An object is one real instance built from that class.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(2)),

                        seg("The __init__ constructor sets up each object's attributes when it is created.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(3)),

                        seg("Methods are functions inside the class that give objects behavior.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(4)),

                        seg("And inheritance lets you reuse and extend a class instead of starting over. That is object-oriented Python.",
                                Show.of().heading("Recap").bullets(RECAP).reveal(5)),

                        seg("You now think in classes and objects, the way real Python programs are built. Next time we put it all to work on real-world projects. Subscribe so you do not miss it.",
                                Show.of().kicker("EPISODE 10 · COMING NEXT").big("Real-World\nPython", "subscribe to continue"))));
    }
}

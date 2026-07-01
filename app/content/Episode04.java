package app.content;

import java.util.List;

import static app.content.Segment.seg;

public final class Episode04 {

    private static final String[] SYNTAX = {
            "Lists use square brackets []",
            "Tuples use parentheses ()",
            "Dicts use curly braces {}",
            "Sets also use braces {}"
    };

    private static final String[] LIST_TRAITS = {
            "Ordered — positions are kept",
            "Changeable — add or remove",
            "Can hold mixed value types",
            "Allows duplicate items"
    };

    private static final String[] TUPLE_USES = {
            "Great for fixed data",
            "Coordinates like (x, y)",
            "Safer — cannot be changed",
            "Slightly faster than lists"
    };

    private static final String[] DICT_USES = {
            "Fast lookups by key",
            "Model real-world records",
            "Keys must be unique",
            "Values can be anything"
    };

    private static final String[] COMPARE = {
            "List — ordered and changeable",
            "Tuple — fixed, cannot change",
            "Dict — key to value lookups",
            "Set — unique, unordered items"
    };

    private static final String[] RECAP = {
            "Lists hold ordered items in []",
            "Tuples are immutable with ()",
            "Dicts map keys to values {}",
            "Sets store unique values {}"
    };

    public static Spec spec() {
        return new Spec(
                "py4",
                "collections",
                "Lists, Tuples, Dicts & Sets",
                "@yourhandle",
                Lang.PYTHON,
                1920, 1080, 30,
                List.of("#python", "#learnpython", "#programming", "#coding", "#tutorial"),
                List.of(
                        seg("What if one variable could hold your whole shopping list, a user's profile, or every unique visitor to a site? That is exactly what Python collections do, and today you will master all four.",
                                Show.of().kicker("PYTHON BASICS · EPISODE 4").big("Lists, Tuples,\nDicts & Sets", "one variable, many values")),
                        seg("So far each variable held a single value. But real programs juggle many values at once, and giving each its own name would be a nightmare. Collections solve that neatly.",
                                Show.of().heading("Why Collections")
                                        .define("Collection", "a single variable that stores many values together, so you can group and manage related data as one unit.")),
                        seg("Python gives you four core collections. They look similar but behave differently, and choosing the right one makes your code cleaner. Here is the syntax at a glance.",
                                Show.of().heading("The Big Four")
                                        .bullets(SYNTAX).reveal(4)),
                        seg("Let's start with the list, the workhorse of Python. You create one with square brackets and put your values inside, separated by commas.",
                                Show.of().heading("Lists")
                                        .code("fruits = [\"apple\", \"pear\"]\nprint(fruits)").reveal(1)),
                        seg("Print it and Python shows the whole list, keeping your items in the exact order you wrote them. That order is a promise lists always keep.",
                                Show.of().heading("Lists")
                                        .code("fruits = [\"apple\", \"pear\"]\nprint(fruits)").reveal(2)
                                        .output("['apple', 'pear']")),
                        seg("Lists have a few defining traits worth remembering. They stay ordered, they can change after you make them, and they are wonderfully flexible about what they hold.",
                                Show.of().heading("List Traits")
                                        .bullets(LIST_TRAITS).reveal(4)),
                        seg("Because lists are ordered, you can grab items by their position, called an index. Indexes start at zero, and negative numbers count from the end.",
                                Show.of().heading("Index & Slice")
                                        .code("nums = [10, 20, 30, 40]\nprint(nums[0])\nprint(nums[-1])\nprint(nums[1:3])")
                                        .output("10\n40\n[20, 30]")),
                        seg("That last line is a slice. Nums one colon three gives you a smaller list from index one up to, but not including, index three. Slicing is everywhere in Python.",
                                Show.of().heading("Slicing")
                                        .code("nums = [10, 20, 30, 40]\nprint(nums[0])\nprint(nums[-1])\nprint(nums[1:3])")
                                        .highlight(4)
                                        .output("10\n40\n[20, 30]")),
                        seg("Since lists can change, they come with handy methods. Append adds an item to the end, remove deletes one by value, and len tells you how many items there are.",
                                Show.of().heading("List Methods")
                                        .code("nums = [1, 2, 3]\nnums.append(4)\nnums.remove(2)\nprint(nums)\nprint(len(nums))")
                                        .output("[1, 3, 4]\n3")),
                        seg("To do something with every item, loop over the list with a for loop. Python hands you each element one at a time, no counters needed.",
                                Show.of().heading("Looping")
                                        .code("fruits = [\"apple\", \"pear\"]\nfor fruit in fruits:\n    print(fruit)")
                                        .output("apple\npear")),
                        seg("Next up is the tuple. It looks like a list but uses parentheses, and it has one big difference: once you create it, you cannot change it.",
                                Show.of().heading("Tuples")
                                        .define("Tuple", "an ordered collection written with parentheses that is immutable, meaning its contents are locked once created.")),
                        seg("You make a tuple with parentheses and read from it exactly like a list, using an index. Here we grab the first value of a coordinate pair.",
                                Show.of().heading("Tuples")
                                        .code("point = (3, 4)\nprint(point[0])")
                                        .output("3")),
                        seg("But try to change a tuple's item and Python stops you cold with a TypeError. That protection is the whole point of a tuple.",
                                Show.of().heading("Immutable")
                                        .code("point = (3, 4)\npoint[0] = 9")
                                        .output("TypeError: 'tuple' object does not support item assignment")),
                        seg("If you truly need a new value, you rebuild the whole tuple by reassigning the variable. You are not editing the old one, you are replacing it entirely.",
                                Show.of().heading("Reassigning")
                                        .code("point = (3, 4)\npoint = (9, 4)\nprint(point)")
                                        .output("(9, 4)")),
                        seg("So when would you pick a tuple over a list? Whenever the data should never change: fixed settings, coordinates, or values you want to keep safe from accidental edits.",
                                Show.of().heading("When Tuples")
                                        .bullets(TUPLE_USES).reveal(4)),
                        seg("Now the dictionary, or dict. Instead of positions, it stores pairs: a key and its value. Think of it as a labelled record you look things up by name.",
                                Show.of().heading("Dictionaries")
                                        .define("Dictionary", "a collection of key-value pairs written with curly braces, where each unique key maps directly to a value.")),
                        seg("Create a dict with curly braces and colon-separated pairs. You can also add a new pair later just by assigning to a fresh key.",
                                Show.of().heading("Dictionaries")
                                        .code("user = {\"name\": \"Ada\"}\nuser[\"age\"] = 36\nprint(user)")
                                        .output("{'name': 'Ada', 'age': 36}")),
                        seg("To read a value, put its key in square brackets. To add or update one, assign to that key. Here we look up a name, then add a city.",
                                Show.of().heading("Access & Add")
                                        .code("user = {\"name\": \"Ada\"}\nprint(user[\"name\"])\nuser[\"city\"] = \"London\"\nprint(user)")
                                        .output("Ada\n{'name': 'Ada', 'city': 'London'}")),
                        seg("Loop over a dict with items to get each key and value together. This is perfect for printing or processing every field in a record.",
                                Show.of().heading("Looping Dicts")
                                        .code("user = {\"name\": \"Ada\",\n        \"age\": 36}\nfor k, v in user.items():\n    print(k, v)")
                                        .output("name Ada\nage 36")),
                        seg("Dictionaries shine whenever you need fast lookups or want to model something from the real world, like a user, a product, or a config with named settings.",
                                Show.of().heading("When Dicts")
                                        .bullets(DICT_USES).reveal(4)),
                        seg("The last collection is the set. It also uses curly braces, but it stores only unique, unordered values. It is built for one job: no duplicates allowed.",
                                Show.of().heading("Sets")
                                        .define("Set", "an unordered collection of unique values written with curly braces, where any duplicates are automatically removed.")),
                        seg("Watch what happens with repeats. We put in two twos and two threes, but the set quietly keeps just one of each. Order is not guaranteed either.",
                                Show.of().heading("Sets")
                                        .code("nums = {1, 2, 2, 3, 3}\nprint(nums)")
                                        .output("{1, 2, 3}")),
                        seg("A common trick is passing a list to set to strip duplicates in one line. Here three tags become two unique ones instantly.",
                                Show.of().heading("Unique Values")
                                        .code("tags = [\"a\", \"b\", \"a\"]\nunique = set(tags)\nprint(unique)")
                                        .output("{'a', 'b'}")),
                        seg("Four collections, four jobs. Let's line them up so the choice becomes obvious. Reach for a list when order matters and things change.",
                                Show.of().heading("Which One?")
                                        .bullets(COMPARE).reveal(1)),
                        seg("Choose a tuple when the data is fixed and must stay that way. It is your read-only, tamper-proof option.",
                                Show.of().heading("Which One?")
                                        .bullets(COMPARE).reveal(2)),
                        seg("Pick a dict when you want to look things up by a meaningful key instead of a position. Names, ids, labels, all perfect keys.",
                                Show.of().heading("Which One?")
                                        .bullets(COMPARE).reveal(3)),
                        seg("And use a set when uniqueness is the whole point and order does not matter. Deduplicating and membership checks are its specialty.",
                                Show.of().heading("Which One?")
                                        .bullets(COMPARE).reveal(4)),
                        seg("Let's lock it in. Lists hold ordered items in square brackets and you can change them freely.",
                                Show.of().heading("Recap")
                                        .bullets(RECAP).reveal(1)),
                        seg("Tuples use parentheses and are immutable, so they guard fixed data from any change.",
                                Show.of().heading("Recap")
                                        .bullets(RECAP).reveal(2)),
                        seg("Dicts map keys to values inside curly braces, giving you fast, readable lookups by name.",
                                Show.of().heading("Recap")
                                        .bullets(RECAP).reveal(3)),
                        seg("And sets store unique values, quietly dropping any duplicates for you. Master these four and you can shape almost any data.",
                                Show.of().heading("Recap")
                                        .bullets(RECAP).reveal(4)),
                        seg("That is your complete toolkit for grouping data in Python. Try building a small program that uses all four and see how naturally they fit together.",
                                Show.of().heading("Well Done")
                                        .define("You did it", "you now know lists, tuples, dicts, and sets, and when to reach for each one in real code.")),
                        seg("Next episode we bring these to life with decisions and repetition: if statements, loops, and the logic that makes programs think. Subscribe so you don't miss it.",
                                Show.of().kicker("EPISODE 5 · COMING NEXT").big("Control Flow", "subscribe to continue"))));
    }
}

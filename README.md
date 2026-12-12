# Epitech OOP Bootcamp (Java)

> Ten days of object-oriented programming in Java, from first classes to generics, design patterns and reflection.

![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Paradigm](https://img.shields.io/badge/paradigm-OOP-blue)
![Days](https://img.shields.io/badge/days-10-informational)
![School](https://img.shields.io/badge/Epitech-Montpellier-0F6AB4)

## Overview

This repository gathers the **Object-Oriented Programming bootcamp** (module `B-OOP-300`) of the third year of the Epitech Bachelor in Montpellier. The bootcamp is a sequence of daily pools: every day introduces a new OOP concept through small, focused Java exercises.

Each folder `d01` to `d10` is one day of the bootcamp. Every day was originally its own repository; they were imported here **with their full git history**, so the commit-by-commit progress of each exercise is preserved.

## Features

- **10 days, ~100 Java source files**, all plain Java with no external dependency or build tool.
- A progressive curriculum: syntax basics, classes, packages, inheritance, interfaces, exceptions, generics, design patterns, annotations and reflection.
- Fun, story-driven exercises: geckos, astronauts eating Mars bars, sharks and canaries, space marines against monsters, RPG characters, Santa's elves and a sandwich shop.
- Full original history (Aug 31 to Sep 13, 2026) kept through the import.

## Day-by-day summary

| Day | Theme | OOP concepts | Exercises and main classes |
|-----|-------|--------------|----------------------------|
| [d01](d01) | Java basics | Static methods, strings, loops, `switch`, `ArrayList`, varargs | `Ex01` string concat, `Ex02` repeated "woof", `Ex03` print an `ArrayList`, `Ex04` movie titles via `switch`, `Ex05` varargs to list, `Ex06` look-and-say sequence |
| [d02](d02) | First classes | Constructors and overloading, encapsulation (private fields, getters/setters), method overloading, object interaction | `Gecko` built up across `ex_01` to `ex_08` (name, age, energy, `status`, `eat`, `work`, `fraternize`), then `Snake` |
| [d03](d03) | Packages | Packages and imports, name clashes resolved with fully qualified names, static counters for IDs, collections of objects | `chocolate.Mars` vs `planet.Mars`, `planet.moon.Phobos`, `Astronaut` with overloaded `doActions`, `Team` managing a `List<Astronaut>` |
| [d04](d04) | Inheritance | `extends`, `super(...)`, `protected` members, nested `enum`, static class counters, method overriding, `instanceof` | `Animal` base class, `Cat`, `Canary`, `Shark`, `BlueShark`, `GreatWhite` (who can eat whom) |
| [d05](d05) | Interfaces and abstract classes | `interface`, abstract classes and methods, polymorphism, overriding with `super` calls | `Fighter` interface, abstract `Unit`, `SpaceMarine`, `Monster`, `Weapon`; `TacticalMarine`, `AssaultTerminator`, `RadScorpion`, `SuperMutant`, `PlasmaRifle`, `PowerFist`, `SpaceArena` |
| [d06](d06) | Interfaces and exceptions | `Movable` interface, `final` fields and methods, custom checked exceptions, `throws` and `try`/`catch` | Abstract `Character`, `Warrior`, `Mage`; `exceptions/` variant with `WeaponException` and `tryToAttack` |
| [d07](d07) | Generics | Generic classes, bounded generic methods (`<T extends Comparable<T>>`), `Comparable`, wildcards (`List<? extends Character>`) | `Solo<T>`, `Pair<T, V>`, `Duet.min/max`, `Character implements Comparable`, `Battalion` fights |
| [d08](d08) | Design patterns | Composite, Decorator, Factory, Observer; packages per pattern | `Composite/` (`Sentence`, `Word`, `SentenceComposite`), `Decorator/` (`Warrior`, `FireSword`, `Shield`), `Factory/` (`Factory`, `Elf`, `Toy`, `GiftPaper`, `NoSuchToyException`), `Observer/` (`Order`, `Customer`) |
| [d09](d09) | Annotations and reflection | Custom runtime annotations (`@Retention`, `@Target`), `java.lang.reflect` (`Method`, `Field`, `getDeclaredConstructor`) | `@Test`, `@Before`, `@After`, `@BeforeClass`, `@AfterClass`, `Inspector<T>` class introspection, `TestRunner` running `@Test` methods |
| [d10](d10) | Final project: a food shop | Interfaces, abstract classes, bounded generics, `Class<? extends Food>` as map keys, custom exceptions, `Map` | `Food`, `Bread`, `Drink`, `Dessert`, `Sandwich` families, generic `Menu<D, M>` (`Breakfast`, `Lunch`, `AfternoonTea`, 10% off), `Stock`, `CustomerOrder`, `Example` |

## Tech stack

- **Language:** Java (uses `switch` arrow labels and `List.of`, so a modern JDK is needed; developed and checked with JDK 21)
- **Tooling:** `javac` / `java` only, no Maven or Gradle
- **Version control:** git, with each day's history imported into its own subfolder

## Project structure

```text
epitech-oop-bootcamp/
├── d01/            # ex_01 ... ex_06, one class per exercise (Ex01.java ... Ex06.java)
├── d02/            # ex_01 ... ex_08, the Gecko class growing step by step (+ Snake in ex_08)
├── d03/            # Astronaut, Team, ex_01/Mars, chocolate/Mars, planet/Mars, planet/moon/Phobos
├── d04/            # Animal hierarchy: Cat, Canary, Shark, BlueShark, GreatWhite
├── d05/            # Fighter, Unit, SpaceMarine, Monster, Weapon and their subclasses
├── d06/            # Character, Warrior, Mage, Movable
│   └── exceptions/ #   same hierarchy with WeaponException
├── d07/            # Solo, Pair, Duet, Character (Comparable), Battalion
├── d08/
│   ├── Composite/
│   ├── Decorator/
│   ├── Factory/
│   └── Observer/
├── d09/            # annotations, Inspector, TestRunner
├── d10/            # food shop: Food hierarchy, Menu, Stock, CustomerOrder, Example
└── docs/assets/    # screenshots used in this README
```

## Getting started

### Prerequisites

- A JDK, version 21 recommended (`java -version` and `javac -version` should both work)

### Install

```bash
git clone https://github.com/mathis091/epitech-oop-bootcamp.git
cd epitech-oop-bootcamp
```

### Compile and run

The exercises are libraries of classes graded by the school's test suite, so most days have no `main` method. Compile a day into an output folder:

```bash
# flat days (d04, d05, d06, d07, d09, d10)
cd d10
javac -d ../out/d10 *.java

# d01 and d02: one folder per exercise
cd d02/ex_08
javac -d ../../out/d02 *.java

# d03: classes in packages
cd d03
javac -d ../out/d03 *.java chocolate/*.java planet/*.java planet/moon/*.java

# d08: one package per pattern
cd d08
javac -d ../out/d08 */*.java
```

Day 10 ships a runnable `Example` class:

```bash
cd d10
javac -d ../out/d10 *.java
java -cp ../out/d10 Example
# The softbread costs 1.2 euros and contains 500 calories.
```

## Usage examples

To try the other days, drop a small driver class next to the sources (or anywhere, and add the compiled day to the classpath). For example, for day 10:

```java
public class OrderDemo {
    public static void main(String[] args) throws Exception {
        Stock stock = new Stock();
        CustomerOrder order = new CustomerOrder(stock);
        order.addMenu(new Breakfast<>(new Coke(), new FrenchBaguette()));
        order.addMenu(new Lunch<>(new AppleSmoothie(), new HamSandwich()));
        order.addItem(new CheeseCake());
        order.printOrder();
        System.out.println("Cokes left in stock: " + stock.getNumberOf(Coke.class));
    }
}
```

And for the day 8 design patterns:

```java
import Decorator.*;
import Observer.*;
import Factory.*;

Warrior w = new Shield(new FireSword(new KingWarrior()));   // hp 60 + 10, dmg 10 + 3
Order o = new Order();
o.addObserver(new Customer());
o.setData("43.61, 3.87", "Montpellier", 12);                // notifies the Customer
Elf elf = new Elf(new Factory());
elf.pickToy("teddy");
elf.pickPapers(1);
elf.pack();                                                 // wraps the toy in gift paper
```

## Screenshots

Console output of small driver programs (like the ones above) run against the bootcamp classes:

**Day 10: generic menus, stock and customer order**

![Day 10 order demo](docs/assets/d10-order-demo.png)

**Day 8: Decorator, Observer and Factory patterns**

![Day 8 patterns demo](docs/assets/d08-patterns-demo.png)

**Day 9: class inspection with reflection and an annotation-based test runner**

![Day 9 reflection demo](docs/assets/d09-reflection-demo.png)

## Notes

- `d05/SpaceArena.fight()` is unfinished: it checks that both sides have fighters, then enters an empty loop. The rest of day 5 (units, weapons, attacks, AP recovery) is implemented.
- `d06` contains two versions of the same hierarchy: the base one at the root, and the exception-based one in `d06/exceptions/`.

## Authors

- **mathis091** ([@mathis091](https://github.com/mathis091))

## Context

This is a school project made at **Epitech Montpellier** (Bachelor, promo 2028) as part of the third-year object-oriented programming bootcamp. The exercise subjects belong to Epitech; this repository contains the student's solutions.

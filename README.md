# Polynomial Calculator

![Java](https://img.shields.io/badge/Java-E76F00?style=flat&logo=openjdk&logoColor=white) ![Swing](https://img.shields.io/badge/Swing-5382A1?style=flat)

A Java Swing desktop calculator that works with whole polynomials instead of single numbers.

![Polynomial Calculator](screenshots/calculator.png)

## Features

- Add, subtract, multiply and divide two polynomials, with quotient and remainder
- Evaluate P1, P2 or the result for any value of X
- Find the real roots of a result of degree 1 or 2
- Show the result in infix, prefix and postfix notation
- Email format check before the calculator is unlocked

## How it works

Polynomials are stored in a linked list written from scratch (`LinkedList`, `Node`, `Term`), sorted from the highest power to the lowest. Prefix and postfix conversion uses a stack.

## Run

```bash
javac -d build src/testfinal2/*.java
java -cp build testfinal2.Testfinal2
```

Type polynomials with a capital `X` and whole-number coefficients, for example `X^2-3X+2`.

## Tech

Java 8 or later, Swing

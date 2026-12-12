# Data Structures & Algorithms (Java)

A small Java project for practicing data structures and algorithms. It is organized as a Java module (`Data_Structures_Algo`) with one package per topic. The first topic is **recursion**, starting with a console program that computes the factorial of a number.

## What's inside

| File | Description |
|------|-------------|
| `module-info.java` | Declares the `Data_Structures_Algo` Java module. |
| `Recursion/Calculate_nFact.java` | Reads an integer from the console and computes `n!` using a recursive method. |

## How the factorial works

The program defines `factorial(int n)` recursively:

- **Base case:** `factorial(0)` returns `1`.
- **Recursive case:** `factorial(n)` returns `n * factorial(n - 1)`.

Each call waits for the smaller problem `factorial(n - 1)` to finish, so for `n = 5` the calls expand to `5 * 4 * 3 * 2 * 1 * 1 = 120` and then return back up the call stack.

## Requirements

- Java 9 or newer (needed for `module-info.java`). Java 17 or newer is recommended.

## Build and run

From the folder that contains `module-info.java` and the `Recursion` folder:

```bash
# compile
javac -d bin module-info.java Recursion/Calculate_nFact.java

# run
java --module-path bin -m Data_Structures_Algo/Recursion.Calculate_nFact
```

If you prefer to ignore the module and run it as a plain class:

```bash
javac -d bin Recursion/Calculate_nFact.java
java -cp bin Recursion.Calculate_nFact
```

You can also open the project in Eclipse or IntelliJ and run `Calculate_nFact` directly.

## Example

```
Enter the number from 1 to 100
5
5! = 120
```

## Known limitations

- **Integer overflow:** the result is stored in an `int`, so it is only correct up to `12!`. From `13!` onward the value overflows and prints a wrong number, even though the prompt allows input up to 100.
- **Negative input:** a negative `n` never reaches the base case and ends in a `StackOverflowError`.
- **No input validation:** non-numeric input throws an `InputMismatchException`.

## Ideas for improvement

- Use `long` (correct up to `20!`) or `java.math.BigInteger` (any size, needed for `100!`).
- Reject negative numbers and handle invalid input with a clear message.
- Add an iterative version and compare it with the recursive one.
- Add JUnit tests for `0!`, `1!`, `5!` and `12!`.
- Add more topics as new packages, such as sorting, searching, linked lists, stacks, queues and trees.

## Author

Bhargav Sai Gundapaneni — [GitHub](https://github.com/bhargavasai-creator) · [LinkedIn](https://www.linkedin.com/in/bhargavgundapaneni)

## Exercise 1 – Split a Study Session

**Prediction for 24 minutes:**

If the total study time is 24 minutes, the program will calculate 0 complete blocks and 24 leftover minutes because a full block requires 25 minutes.

**Why 60.0 matters:**

Using 60.0 instead of 60 allows Java to perform decimal division instead of integer division, preserving the fractional part of the result.

## Exercise 2 – Read a Study Profile

**Concepts practiced:** Scanner, nextInt(), nextLine(), trim(), isEmpty(), toUpperCase(), charAt(), and if/else statements.

**Difference between reading a token and reading a line:**

Reading a token takes the next individual value from the input, while reading a line captures the entire line, including spaces. For example, nextInt() reads an integer, while nextLine() reads a full line of text. After using nextInt(), an extra nextLine() is needed to consume the remaining newline before reading the user's name.

**Test cases:**
- 45 minutes, Ana Lee: Valid profile displayed.
- 45 minutes, name with extra spaces: Spaces at the beginning and end are removed.
- 45 minutes, spaces only: Invalid name displayed.

## Exercise 3 - Calculate a Delivery Fee

In this exercise, I practiced using logical operators to combine multiple conditions. I learned that `&&` requires both conditions to be true, while `||` only requires one. I also learned how to validate a subtotal before calculating the delivery fee and total. All five test cases produced the expected results.

## Exercise 4 – Build a Repeating Menu

**Concepts practiced:** `switch`, `case`, `break`, `default`, `do-while`, and `Scanner`.

**Program explanation:**

The program uses a `do-while` loop to repeatedly display a study menu. The `switch` statement selects an action based on the user's input. Each `break` exits the `switch`, while the loop condition determines whether the menu should appear again.
**Reflection:**

I learned that `break` inside a `switch` does not automatically stop the surrounding `do-while` loop. The menu continues until the user enters 0. I also practiced using `default` to handle unsupported options.

**Testing:** All four test cases worked as expected.

## Exercise 5 – Track a Savings Target

**Concepts practiced:** `while` loops, counters, accumulators, and loop conditions.

**Program explanation:**

The program calculates how many weeks are needed to reach a savings target. The `balance` variable works as an accumulator because it increases by the weekly deposit, while `week` works as a counter because it increases by one after each deposit.

**Additional Tests:**

- Target 28: 4 weeks, final balance 28.
- Target 0: 0 weeks, no deposits needed.

**Reflection:**

Using `balance != target` would be unsafe because the balance could skip over the exact target. For example, deposits of 7 would increase the balance from 28 to 35 without ever reaching exactly 30.

If the weekly deposit were zero and the target were positive, the loop would never end because the balance would not increase.

I learned that a `while` loop checks its condition before each iteration and that the loop must make progress toward its stopping condition.

**Testing:** All three test cases produced the expected results.


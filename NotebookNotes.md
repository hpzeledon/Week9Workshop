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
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

## Exercise 6 – Accept Only Valid Input

**File:** `ValidatedMinutes.java`

### Concepts Practiced
- Input validation using `while` loops.
- Converting Strings into integers with `Integer.parseInt()`.
- Handling invalid input using `try/catch`.
- Using a Boolean variable to control a loop.

### How the Program Works

The program asks the user to enter study minutes between 1 and 120. It reads the input as a String and tries to convert it into an integer.

If the input is not a whole number, the program displays an error message. If the number is outside the allowed range, it asks the user to try again.

The loop continues until a valid number is entered.

### Test Results

| Input | Expected Output | Actual Result |
|---|---|---|
| hello | Enter a whole number | Passed |
| -3 | Use 1 through 120 | Passed |
| 121 | Use 1 through 120 | Passed |
| 2.5 | Enter a whole number | Passed |
| 45 | Accepted: 45 | Passed |

### Conversion Failure vs. Range Failure

A conversion failure happens when the input cannot be converted into an integer, such as "hello" or "2.5".

A range failure happens when the input is a valid integer but is outside the allowed range, such as -3 or 121.

### Reflection

In this exercise, I learned how to handle invalid user input without stopping the program. I also practiced using a Boolean variable to control a loop and `try/catch` to handle conversion errors.

One important thing I learned is that a number can be a valid integer but still be outside the range required by the program.

### Code

    import java.util.Scanner;
    
    public class ValidatedMinutes {
    public static void main(String[] args) {



        Scanner input = new Scanner(System.in);
        boolean accepted = false;

        while (!accepted) {

        System.out.print("Enter study minutes: ");
        String text = input.nextLine().trim();

        try {
            int minutes = Integer.parseInt(text);
            if (minutes >= 1 && minutes <= 120) {
                System.out.println("Accepted: " + minutes);
                accepted = true;
            } else {
                System.out.println("Use 1 through 120");
            }

        } catch (NumberFormatException ex) {
            System.out.println("Enter a whole number");
        } }
    }
    }

## Exercise 7 – Summarize Practice Minutes

**File:** `PracticeSummary.java`

**Concepts practiced:** Arrays, `for` loops, accumulators, counters, maximum values, and array indexes.

**Program explanation:**

The program goes through an array containing five days of study minutes. It calculates the total, daily average, number of days with at least 30 minutes, and the highest number of minutes with its corresponding day.

**Results:**
- Total: 140 minutes
- Daily average: 28.0 minutes
- Days with at least 30 minutes: 3
- Maximum: 40 minutes on day 4

**Reflection:**

I used a `for` loop to go through each element in the array. I learned that array indexes start at 0, so I need to add 1 when displaying the day number.

Using `>` instead of `>=` when updating the maximum keeps the earliest day if two days have the same highest value. Also, using `i < minutes.length` prevents accessing an index outside the array.

## Exercise 8 – Find a Book Code

**File:** `BookSearch.java`

**Concepts practiced:** Arrays, linear search, String comparison, `equalsIgnoreCase()`, sentinel values, and `break`.

**Program explanation:**

The program asks the user for a book code and searches through an array. It uses `equalsIgnoreCase()` to compare the codes without considering capitalization.

If a match is found, the program displays its shelf position, starting at 1. If no match is found, it displays "Code not found". Empty input is rejected before searching.

**Reflection:**

I learned how to use a linear search to find a String inside an array. The variable `foundIndex` starts at -1 because -1 is not a valid array index, making it useful for indicating that no match was found. Starting with 0 would be confusing because index 0 is a valid position.

Using `break` after finding a match ensures that the program returns the first occurrence of a code, even when duplicates exist in the array.

I also learned that `equalsIgnoreCase()` compares String contents without considering capitalization, unlike `==`, which compares object references.

## Exercise 9 – Analyze a Practice Grid

**File:** `PracticeGrid.java`

In this exercise, I worked with a two-dimensional array and nested `for` loops. Each row represents a student, and each column represents a practice day.

The program calculates the total for each student, the total for each day, the grand total, and the average per cell.

**Expected results:**
- Student totals: 6, 6, and 7.
- Day totals: 5, 8, and 6.
- Grand total: 19.
- Average: 2.11.

**Notes:**

The `rowTotal` variable resets to zero at the beginning of each student's row. If it were initialized only once before the outer loop, the student totals would keep adding up instead of showing separate totals.

The `grandTotal` variable stays outside both loops because it needs to accumulate all the values. I used the `dayTotals` array to combine values from different rows that belong to the same day.

The average is calculated using the number of cells rather than manually entering 9, so the program also works with other grid sizes.

## Exercise 10 – Refactor an Analyzer

**File:** `MinutesAnalyzer.java`

In this exercise, I practiced creating static methods to organize calculations instead of putting everything inside the main method.

I created three methods:

- `sum()` takes an integer array and returns the total of its values. It returns 0 if the array is empty.
- `countAtLeast()` takes an array and a threshold, then counts how many values meet or exceed that threshold. It returns 0 for an empty array.
- `average()` takes an array and returns its decimal average. It uses the `sum()` method to calculate the total and throws an `IllegalArgumentException` if the array is empty.

**Expected results:**

For the original array, the total is 140, the count at threshold 30 is 3, and the average is 28.0.

For the array `{1, 2}`, the average is 1.5.

For an empty array, the sum and count are 0, while the average produces the expected exception.

**Reflection:**

I learned that using methods makes the program easier to read and allows the same calculations to be reused with different arrays.

Returning a value is more useful than printing inside a calculation method because the result can be stored or used in another operation.

An empty array cannot have an arithmetic average because there are no values to divide by, so the program throws an exception instead.
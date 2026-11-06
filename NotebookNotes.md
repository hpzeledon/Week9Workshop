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

## Exercise 11 – Revisit the Seven-Game Challenge

**File:** `PlayerConsistency.java`

In this exercise, I worked with arrays, methods, and loops to analyze a player's scores from seven games.

The program first stores all seven scores in an array. Then it calculates the average using a separate method and checks which games scored above that average.

**Test Results:**

**Test 1:** 12, 18, 10, 20, 15, 22, 8

- Average: 15.00
- Games above average: 2, 4, and 6
- Result: Needs more consistency

**Test 2:** Seven games with 10 points each

- Average: 10.00
- No games above average
- Result: Needs more consistency

**Test 3:** 0, 10, 10, 10, 10, 10, 10

- Average: 8.57
- Six games above average
- Result: Consistent performance

**Reflection:**

I learned why it is useful to store values in an array before analyzing them. The average depends on all seven scores, so I cannot reliably decide which games are above average while the first few scores are still being entered.

I also practiced using a separate method to calculate the average and using a second loop to check the scores.

A score equal to the average does not count because the condition uses `>` instead of `>=`.

## Exercise 12 – Create a Study Tracker

**Files:** `StudyTracker.java` and `StudyTrackerDemo.java`

In this exercise, I practiced creating a class with private fields, a constructor, and instance methods.

The StudyTracker class stores a student's name and total study minutes. The constructor sets the name and starts the total at zero.

The `addSession()` method only accepts sessions between 1 and 120 minutes. Invalid sessions return false without changing the total. The getter methods return the student's name and total minutes, while `hasReachedGoal()` checks whether the student reached a specific goal.

**Expected Results:**

Ana's sessions of 25 and 35 minutes are accepted, but -5 is rejected. Her total is 60 minutes, so she reaches her goal.

Ben's session of 20 minutes is accepted. His total is 20, so he does not reach the goal.

I also tested 0 and 121 minutes on Ana. Both should be rejected, keeping her total at 60.

**Reflection:**

I learned that each object has its own data, even when both objects are created from the same class.

Using private fields helps protect the information because other classes cannot change it directly. Instead, the `addSession()` method checks if the input is valid before updating the total.

I also learned how constructors initialize objects and how instance methods work with the data of a specific object.

## Final Reflection – Logic Workshop Week 9

### Self-Check and Reasoning Notes

During this workshop, I practiced Java fundamentals, including variables, conditional statements, loops, arrays, methods, input validation, and basic object-oriented programming.

I worked through the first exercises step by step and corrected some mistakes while testing my code in IntelliJ IDEA.

### Mistakes I Made and Corrected

**Exercise 3 – Logical Operators**

One mistake I made was writing `member = true` inside a condition instead of using `member` directly.

I learned that `=` assigns a value, while `==` compares values. Since `member` is already a Boolean variable, I can use it directly with `&&`.

I corrected the condition to:

`(subTotal >= 50) || (member && subTotal >= 30)`

Testing a subtotal of 30 with membership set to false helps reveal this mistake because the customer should not receive free delivery.

**Exercise 4 – Repeating Menu**

At first, I displayed `3 Exit` even though the loop was supposed to stop when the user entered 0.

I corrected the menu to display `0 Exit` and completed the `switch` statement with the required cases.

I also learned that `break` exits the `switch`, while the condition of the `do-while` determines whether the menu repeats.

**Exercise 7 – Arrays and Averages**

I originally declared two variables for the total but only used one of them. I removed the unnecessary variable.

I also wrote the average calculation without converting the total to a `double`. This could cause integer division and remove the decimal part.

I corrected the calculation to:

`double dailyAverage = (double) totalMinutes / minutes.length;`

With the original values, the result was still 28.0, so this mistake was easier to understand by considering an array whose average was not a whole number.

### Connecting the Concepts

**1. How are an array index and a displayed item number different?**

Array indexes in Java start at 0, while displayed day or game numbers usually start at 1. For example, `minutes[0]` represents the first day. This is why I use `i + 1` when displaying a day or game number.

**2. What should happen when an object rejects an operation?**

The object's data should remain unchanged. In Exercise 12, an invalid study session must return false without adding minutes to the student's total.

**3. Why are methods useful?**

Methods allow calculations to be reused without repeating code. They also make programs easier to understand because each method has a specific responsibility.

**4. Why do some exercises need a second loop?**

Sometimes a calculation depends on all the values in an array. In Exercise 11, I need to calculate the average of seven games before identifying which scores are above that average.

### Preparation for the Next OOP Lesson

For the next lesson, I would create a class called `PracticeRecord`.

It would have two private fields:

- `studentName`: stores the student's name.
- `totalMinutes`: stores the accumulated practice time.

It would also have two instance methods:

- `addPractice(int minutes)`: adds practice minutes only when the duration is valid.
- `getTotalMinutes()`: returns the current total without modifying it.

The main rule would be that invalid practice durations must not change the stored total.

One question I still have is when it is better to use a constructor to set initial values instead of assigning them directly in the fields.

### Final Reflection

This workshop helped me understand how different Java concepts work together. The most useful part for me was learning to identify mistakes in my own code, especially with logical operators and integer division.

I completed the earlier exercises through guided practice and used AI assistance to finish the later exercises more efficiently. I still need to verify some of the final programs in IntelliJ.

Overall, I feel more comfortable reading Java code and understanding how conditions, loops, arrays, and methods work together.
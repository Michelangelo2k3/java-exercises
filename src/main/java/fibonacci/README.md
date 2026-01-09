# Fibonacci

## Exercise
Write a program that prints the first 50 numbers of the Fibonacci
sequence starting at 0.

In the Fibonacci sequence, each number is the sum of the two
previous ones.

Example:
0, 1, 1, 2, 3, 5, 8...

## Solution
The solution is done using a `for` loop.

Two variables are used to store the current number and the next one.
In each iteration, the current number is printed and the next value
is calculated.

The number of values to print is passed as a parameter to avoid
using a fixed number inside the method.

The `long` type is used to prevent overflow.

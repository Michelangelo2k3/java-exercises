# Anagram Checker

## Exercise
Create a function that receives two words and returns `true` or
`false` depending on whether they are anagrams.

Two words are anagrams if one can be formed by rearranging all
the letters of the other.

Identical words are not considered anagrams.

## Solution
First, the program checks if the words are equal or have different
lengths. In those cases, they cannot be anagrams.

Then, both words are converted into character arrays.
The arrays are sorted and compared.

If both arrays are equal after sorting, the words are anagrams.

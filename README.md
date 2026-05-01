# 50 Java Coding Questions

A collection of 50 beginner to intermediate level Java coding questions covering loops, conditionals, arrays, strings, and recursion.

## How to Run

```bash
# Compile a file
javac Q01_SumOfTwoNumbers.java

# Run the compiled file
java Q01_SumOfTwoNumbers
```

---

## Questions

### Basic Operations (Q01 - Q05)

#### Q01: Sum of Two Numbers
Read two integers and print their sum.

| Input | Output |
|-------|--------|
| `15`<br>`13` | `28` |

**File:** `Q01_SumOfTwoNumbers.java`

---

#### Q02: Swap Two Variables
Swap two integers without using a third variable.

| Input | Output |
|-------|--------|
| `10`<br>`20` | `20`<br>`10` |

**File:** `Q02_SwapTwoVariables.java`

---

#### Q03: Greatest of Three Numbers
Find the greatest among three distinct integers.

| Input | Output |
|-------|--------|
| `45`<br>`98`<br>`23` | `The greatest number is 98.` |

**File:** `Q03_GreatestOfThree.java`

---

#### Q04: Even or Odd
Check if a number is even or odd.

| Input | Output |
|-------|--------|
| `42` | `Even` |
| `17` | `Odd` |

**File:** `Q04_EvenOrOdd.java`

---

#### Q05: Type Conversion
Convert float to int and int to float.

| Input | Output |
|-------|--------|
| `12.95`<br>`7` | `12`<br>`7.0` |

**File:** `Q05_TypeConversion.java`

---

### Loops & Iteration (Q06 - Q10)

#### Q06: Print Numbers in Range
Print all numbers from N to M (inclusive).

| Input | Output |
|-------|--------|
| `5`<br>`9` | `5`<br>`6`<br>`7`<br>`8`<br>`9` |

**File:** `Q06_PrintNumbersInRange.java`

---

#### Q07: Multiplication Table of 4
Print multiplication table of 4 (1 to 10).

| Input | Output |
|-------|--------|
| None | `4 x 1 = 4`<br>`4 x 2 = 8`<br>`...`<br>`4 x 10 = 40` |

**File:** `Q07_MultiplicationTableOf4.java`

---

#### Q08: Sum of 1 to N
Calculate sum of integers from 1 to N.

| Input | Output |
|-------|--------|
| `5` | `15` |
| `10` | `55` |

**File:** `Q08_SumOf1ToN.java`

---

#### Q09: Filtered Number Print
Print numbers 1-100 not divisible by 2 or 3.

| Input | Output |
|-------|--------|
| None | `1`<br>`5`<br>`7`<br>`11`<br>`13`<br>`...` |

**File:** `Q09_FilteredNumberPrint.java`

---

#### Q10: Print Even Numbers
Print all even numbers from 2 to 100.

| Input | Output |
|-------|--------|
| None | `2`<br>`4`<br>`6`<br>`...`<br>`100` |

**File:** `Q10_PrintEvenNumbers.java`

---

### Prime Numbers & Fibonacci (Q11 - Q15)

#### Q11: Prime Number Check
Check if a number is prime.

| Input | Output |
|-------|--------|
| `13` | `Prime` |
| `15` | `Not Prime` |

**File:** `Q11_PrimeNumberCheck.java`

---

#### Q12: Prime Numbers in Range
Print all primes between N and M.

| Input | Output |
|-------|--------|
| `10`<br>`20` | `11`<br>`13`<br>`17`<br>`19` |

**File:** `Q12_PrimesInRange.java`

---

#### Q13: Fibonacci Series (Iterative)
Print first K terms of Fibonacci series.

| Input | Output |
|-------|--------|
| `8` | `0 1 1 2 3 5 8 13` |

**File:** `Q13_FibonacciIterative.java`

---

#### Q14: Fibonacci Series (Recursive)
Find N-th Fibonacci term using recursion.

| Input | Output |
|-------|--------|
| `7` | `13` |
| `10` | `55` |

**File:** `Q14_FibonacciRecursive.java`

---

#### Q15: Sum and Count of Primes (1-10)
Find sum and count of primes between 1-10.

| Input | Output |
|-------|--------|
| None | `Sum: 17`<br>`Count: 4` |

**File:** `Q15_SumAndCountOfPrimes.java`

---

### Conditionals & Characters (Q16 - Q20)

#### Q16: Marriage Eligibility
Check eligibility based on gender and age (M: 21+, F: 18+).

| Input | Output |
|-------|--------|
| `M`<br>`25` | `Eligible for Marriage` |
| `f`<br>`17` | `Not Eligible for Marriage` |

**File:** `Q16_MarriageEligibility.java`

---

#### Q17: Reverse a String
Print the reversed version of a string.

| Input | Output |
|-------|--------|
| `Coding` | `gnidoC` |
| `Hello` | `olleH` |

**File:** `Q17_ReverseString.java`

---

#### Q18: Vowel Checker
Check if a word contains all five vowels (A, E, I, O, U).

| Input | Output |
|-------|--------|
| `Education` | `Contains all five vowels` |
| `Programming` | `Does not contain all five vowels` |

**File:** `Q18_VowelChecker.java`

---

#### Q19: ASCII Value
Print the ASCII value of a character.

| Input | Output |
|-------|--------|
| `D` | `68` |
| `a` | `97` |

**File:** `Q19_ASCIIValue.java`

---

#### Q20: Print Alphabets
Print a-z and A-Z using loops.

| Input | Output |
|-------|--------|
| None | `a b c d e f g h i j k l m n o p q r s t u v w x y z`<br>`A B C D E F G H I J K L M N O P Q R S T U V W X Y Z` |

**File:** `Q20_PrintAlphabets.java`

---

### Number & String Manipulation (Q21 - Q25)

#### Q21: Reverse a Number
Reverse the digits of an integer.

| Input | Output |
|-------|--------|
| `908701` | `107809` |
| `12345` | `54321` |

**File:** `Q21_ReverseNumber.java`

---

#### Q22: GCD of Two Numbers
Find Greatest Common Divisor using Euclidean algorithm.

| Input | Output |
|-------|--------|
| `48`<br>`60` | `12` |
| `54`<br>`24` | `6` |

**File:** `Q22_GCD.java`

---

#### Q23: Anagram Checker
Check if two strings are anagrams.

| Input | Output |
|-------|--------|
| `listen`<br>`silent` | `Anagrams` |
| `hello`<br>`world` | `Not Anagrams` |

**File:** `Q23_AnagramChecker.java`

---

#### Q24: String Palindrome
Check if a string is a palindrome.

| Input | Output |
|-------|--------|
| `madam` | `Palindrome` |
| `hello` | `Not Palindrome` |

**File:** `Q24_StringPalindrome.java`

---

#### Q25: Character Frequency
Count frequency of each character in a string.

| Input | Output |
|-------|--------|
| `hello` | `h: 1`<br>`e: 1`<br>`l: 2`<br>`o: 1` |

**File:** `Q25_CharacterFrequency.java`

---

### Sorting & Arrays (Q26 - Q30)

#### Q26: Bubble Sort
Sort an array using bubble sort algorithm.

| Input | Output |
|-------|--------|
| `[5, 3, 8, 4, 2]` | `[2, 3, 4, 5, 8]` |

**File:** `Q26_BubbleSort.java`

---

#### Q27: Leap Year Check
Check if a year is a leap year.

| Input | Output |
|-------|--------|
| `2020` | `Leap Year` |
| `1900` | `Not a Leap Year` |
| `2000` | `Leap Year` |

**File:** `Q27_LeapYear.java`

---

#### Q28: Non-Repeating Characters
Find characters that appear only once in a string.

| Input | Output |
|-------|--------|
| `swiss` | `w`<br>`i` |

**File:** `Q28_NonRepeatingChars.java`

---

#### Q29: Replace Substring
Replace all occurrences of a substring.

| Input | Output |
|-------|--------|
| `hello world`<br>`world`<br>`Python` | `hello Python` |

**File:** `Q29_ReplaceSubstring.java`

---

#### Q30: Non-Repeating Elements
Find elements that occur only once in an array.

| Input | Output |
|-------|--------|
| `[4, 5, 4, 3, 6, 3, 7]` | `[5, 6, 7]` |

**File:** `Q30_NonRepeatingElements.java`

---

### Factorial & Recursion (Q31 - Q35)

#### Q31: Factorial
Calculate factorial of a number (iterative).

| Input | Output |
|-------|--------|
| `5` | `120` |
| `0` | `1` |

**File:** `Q31_Factorial.java`

---

#### Q32: Sum of Natural Numbers (Recursion)
Sum 1 to N using recursion.

| Input | Output |
|-------|--------|
| `5` | `15` |
| `10` | `55` |

**File:** `Q32_SumNaturalRecursion.java`

---

#### Q33: Palindrome Check
Check if a string is a palindrome (manual comparison).

| Input | Output |
|-------|--------|
| `racecar` | `Palindrome` |
| `hello` | `Not a Palindrome` |

**File:** `Q33_PalindromeCheck.java`

---

#### Q34: Smallest Element
Find the smallest element in an array.

| Input | Output |
|-------|--------|
| `[5, 3, 8, 1, 9, 4]` | `1` |

**File:** `Q34_SmallestElement.java`

---

#### Q35: Reverse Array
Reverse elements of an array.

| Input | Output |
|-------|--------|
| `[1, 2, 3, 4, 5]` | `[5, 4, 3, 2, 1]` |

**File:** `Q35_ReverseArray.java`

---

### More Array & String Operations (Q36 - Q40)

#### Q36: Sort Array
Sort array in ascending order.

| Input | Output |
|-------|--------|
| `[52, 3, 19, 7, 88, 12, 45, 23, 100, 6, 0, 47]` | `[0, 3, 6, 7, 12, 19, 23, 45, 47, 52, 88, 100]` |

**File:** `Q36_SortArray.java`

---

#### Q37: Replace Substring 2
Replace "Python" with "Java" in a string.

| Input | Output |
|-------|--------|
| `I love programming in Python!` | `I love programming in Java!` |

**File:** `Q37_ReplaceSubstring2.java`

---

#### Q38: Remove Spaces
Remove all whitespace from a string.

| Input | Output |
|-------|--------|
| `This is a test string` | `Thisisateststring` |

**File:** `Q38_RemoveSpaces.java`

---

#### Q39: Sum of Digits
Calculate sum of digits of a number.

| Input | Output |
|-------|--------|
| `12345` | `15` |
| `9876` | `30` |

**File:** `Q39_SumOfDigits.java`

---

#### Q40: Largest Element
Find the largest element in an array.

| Input | Output |
|-------|--------|
| `[10, 45, 2, 67, 23]` | `67` |

**File:** `Q40_LargestElement.java`

---

### Advanced Practice (Q41 - Q45)

#### Q41: Factorial (Recursion)
Calculate factorial using recursion.

| Input | Output |
|-------|--------|
| `5` | `120` |
| `7` | `5040` |

**File:** `Q41_FactorialRecursion.java`

---

#### Q42: Reverse Array 2
Reverse array by swapping elements.

| Input | Output |
|-------|--------|
| `[1, 2, 3, 4, 5]` | `[5, 4, 3, 2, 1]` |

**File:** `Q42_ReverseArray2.java`

---

#### Q43: Fibonacci Series (Recursion)
Generate Fibonacci series using recursion.

| Input | Output |
|-------|--------|
| `10` | `[0, 1, 1, 2, 3, 5, 8, 13, 21, 34]` |

**File:** `Q43_FibonacciRecursive2.java`

---

#### Q44: Count Vowels and Consonants
Count vowels and consonants in a string.

| Input | Output |
|-------|--------|
| `Hello World` | `Vowels: 3, Consonants: 7` |

**File:** `Q44_CountVowelsConsonants.java`

---

#### Q45: Count Even and Odd
Count even and odd numbers in an array.

| Input | Output |
|-------|--------|
| `[1, 2, 3, 4, 5, 6]` | `Even: 3, Odd: 3` |

**File:** `Q45_CountEvenOdd.java`

---

### Final Set (Q46 - Q50)

#### Q46: Prime Check 2
Check if a number is prime (with message).

| Input | Output |
|-------|--------|
| `7` | `7 is a prime number` |
| `12` | `12 is not a prime number` |

**File:** `Q46_PrimeCheck2.java`

---

#### Q47: Count Digits
Count the number of digits in a number.

| Input | Output |
|-------|--------|
| `12345` | `5 digits` |
| `100` | `3 digits` |

**File:** `Q47_CountDigits.java`

---

#### Q48: Sum of Array
Calculate sum of all elements in an array.

| Input | Output |
|-------|--------|
| `[1, 2, 3, 4, 5]` | `15` |

**File:** `Q48_SumOfArray.java`

---

#### Q49: Lowercase to Uppercase
Convert lowercase to uppercase without built-in methods.

| Input | Output |
|-------|--------|
| `hello` | `HELLO` |
| `Java` | `JAVA` |

**File:** `Q49_LowerToUpper.java`

---

#### Q50: Multiplication Table
Print multiplication table of a given number.

| Input | Output |
|-------|--------|
| `5` | `5 x 1 = 5`<br>`5 x 2 = 10`<br>`...`<br>`5 x 10 = 50` |

**File:** `Q50_MultiplicationTable.java`

---

## Topics Covered

- **Basic I/O**: Scanner, print statements
- **Operators**: Arithmetic, relational, logical
- **Control Flow**: if-else, switch
- **Loops**: for, while, do-while
- **Arrays**: Traversal, searching, sorting
- **Strings**: Manipulation, comparison, character operations
- **Recursion**: Factorial, Fibonacci, sum
- **Algorithms**: Bubble sort, GCD (Euclidean), prime checking

---

## Quick Reference

| Category | Questions |
|----------|-----------|
| Basic Operations | Q01-Q05 |
| Loops & Iteration | Q06-Q10 |
| Prime & Fibonacci | Q11-Q15 |
| Characters & Strings | Q16-Q20 |
| Number Manipulation | Q21-Q25 |
| Sorting & Arrays | Q26-Q30 |
| Recursion | Q31-Q35 |
| Array Operations | Q36-Q40 |
| Advanced Practice | Q41-Q50 |

---

## Author

Created for Java programming practice and interview preparation.

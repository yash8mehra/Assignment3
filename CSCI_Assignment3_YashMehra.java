/*************************************************************************
* Assignment 3 for CSCI 271-001 Spring 2026
*
* Author: Yash Mehra
* OS: Ubuntu Debian Linux 21.1 / Windows 11
* Compiler: javac 25.0.1
* Date: February 25, 2026
*
* Purpose:
* This program contains six recursive solutions:
*   Q1 - Recursive string length
*   Q2 - Recursive character count in a string
*   Q3 - Recursive maximum in an integer array
*   Q4 - Recursive digit count in a large integer (given as String)
*   Q5 - Recursive string reversal
*   Q6 - Recursive sum of even integers in an array
*
*************************************************************************/
/*******************************************************************
* I declare and confirm the following:
* - I have not discussed this program code with anyone other than my
*   instructor or the teaching assistants assigned to this course.
* - I have not used programming code obtained from someone else,
*   or any unauthorised sources, including the Internet, either
*   modified or unmodified.
* - If any source code or documentation used in my program was
*   obtained from other sources, like a text book or course notes,
*   I have clearly indicated that with a proper citation in the
*   comments of my program.
* - I have not designed this program in such a way as to defeat or
*   interfere with the normal operation of the supplied grading code.
*
* <Yash Mehra>
* <Student's WID>
********************************************************************/
 
public class CSCI_Assignment3_YashMehra {
 
    // =========================================================
    // QUESTION 1 — Recursive String Length
    // =========================================================
    /*****************************<stringLength>****************************
     * Description: Recursively computes the length of input without loop
     *
     * Parameters: input string to measure
     *
     * Pre: input should not be null
     *
     * Post: Returns the number of characters in input
     *
     * Returns: number of characters in input
     *
     * Called by: main
     * Calls: stringLength (recursively)
     *
     * ----- Runtime Analysis -----
     * Each call removes the first character and recurses on the rest
     * Base case: empty string = O(1)
     * Complexity: O(n)
     ***********************************************************************/
    public static int stringLength(String input) {
        // Base case: empty string has length 0
        if (input.isEmpty()) {
            return 0;
        }
        // Recursive case: 1 (for current char) + length of the rest
        return 1 + stringLength(input.substring(1));
    }
 
    // =========================================================
    // QUESTION 2 — Recursive Character Count
    // =========================================================
    /*****************************<countChar>****************************
     * Description: Recursively counts how many times target appears in input
     *
     * Parameters: input string to search, target character to count
     *
     * Pre: input should not be null, target is a single character
     *
     * Post: Returns the number of times target appears in input
     *
     * Returns: count of occurrences of target in input
     *
     * Called by: main
     * Calls: countChar (recursively)
     *
     * ----- Runtime Analysis -----
     * Each call checks the first character and recurses on the rest
     * Base case: empty string = O(1)
     * Complexity: O(n)
     ***********************************************************************/
    public static int countChar(String input, char target) {
        // Base case: nothing left to search
        if (input.isEmpty()) {
            return 0;
        }
        // Check first character; add 1 if it matches target, then recurse on the rest
        int match = 0;
        if (input.charAt(0) == target) {
            match = 1;
        }
        return match + countChar(input.substring(1), target);
    }
 
    // =========================================================
    // QUESTION 3 — Recursive Maximum in Array
    // =========================================================
    /*****************************<max>****************************
     * Description: Recursively finds the maximum integer in numbers
     *
     * Parameters: integer array numbers, startIndex, endIndex
     *
     * Pre: numbers should not be null or empty, startIndex <= endIndex
     *
     * Post: Returns the largest value found in numbers[startIndex..endIndex]
     *
     * Returns: the maximum integer in the sub-array
     *
     * Called by: main
     * Calls: max (recursively)
     *
     * ----- Runtime Analysis -----
     * Each call looks at one element and recurses on the remaining ones
     * Base case: one element left = O(1)
     * Complexity: O(n)
     ***********************************************************************/
    public static int max(int[] numbers, int startIndex, int endIndex) {
        // Base case: only one element left — it is the max of this sub-array
        if (startIndex == endIndex) {
            return numbers[startIndex];
        }
        // Recursive case: find max of the rest, then compare with current element
        int maxOfRest = max(numbers, startIndex + 1, endIndex);
        if (numbers[startIndex] > maxOfRest) {
            return numbers[startIndex];
        }
        return maxOfRest;
    }
 
    // =========================================================
    // QUESTION 4 — Recursive Digit Count in a Large Integer
    // =========================================================
    /*****************************<countDigit>****************************
     * Description: Recursively counts how many times targetDigit appears in number.
     *              number is passed as a String so it can handle huge numbers
     *
     * Parameters: number as a String (handles negatives too), targetDigit to count
     *
     * Pre: number should be a valid integer string, targetDigit should be 0-9
     *
     * Post: Returns the count of targetDigit in number
     *
     * Returns: number of times targetDigit appears in number
     *
     * Called by: main
     * Calls: countDigit (recursively)
     *
     * ----- Runtime Analysis -----
     * Each call checks one character and recurses on the rest
     * Base case: empty string = O(1)
     * Complexity: O(n) where n = number of digits
     ***********************************************************************/
    public static int countDigit(String number, char targetDigit) {
        // Strip a leading minus sign on the very first call
        if (!number.isEmpty() && number.charAt(0) == '-') {
            return countDigit(number.substring(1), targetDigit);
        }
        // Base case: nothing left to search
        if (number.isEmpty()) {
            return 0;
        }
        // Check first character; add 1 if it matches targetDigit, then recurse
        int match = 0;
        if (number.charAt(0) == targetDigit) {
            match = 1;
        }
        return match + countDigit(number.substring(1), targetDigit);
    }
 
    // =========================================================
    // QUESTION 5 — Recursive String Reversal
    // =========================================================
    /*****************************<reverseString>****************************
     * Description: Recursively returns the reverse of input
     *
     * Parameters: input string to reverse
     *
     * Pre: input should not be null
     *
     * Post: Returns input written backwards
     *
     * Returns: the reversed string
     *
     * Called by: main
     * Calls: reverseString (recursively)
     *
     * ----- Runtime Analysis -----
     * Each call grabs the last character and recurses on the rest
     * Base case: empty string or single character = O(1)
     * Complexity: O(n)
     ***********************************************************************/
    public static String reverseString(String input) {
        // Base case: empty string or single character is its own reverse
        if (input.length() <= 1) {
            return input;
        }
        // Recursive case: last char + reverse of everything before it
        return input.charAt(input.length() - 1) + reverseString(input.substring(0, input.length() - 1));
    }
 
    // =========================================================
    // QUESTION 6 — Recursive Sum of Even Integers in Array
    // =========================================================
    /*****************************<sumEven>****************************
     * Description: Recursively sums all even integers in numbers.
     *              Does NOT print anything, only main does the printing
     *
     * Parameters: integer array numbers, startIndex, endIndex
     *
     * Pre: numbers should not be null or empty, startIndex <= endIndex
     *
     * Post: Returns the sum of all even values in numbers[startIndex..endIndex]
     *
     * Returns: sum of even integers in the array
     *
     * Called by: main
     * Calls: sumEven (recursively)
     *
     * ----- Runtime Analysis -----
     * Each call checks one element and recurses on the rest
     * Base case: gone past the last element = O(1)
     * Complexity: O(n)
     ***********************************************************************/
    public static int sumEven(int[] numbers, int startIndex, int endIndex) {
        // Base case: gone past the last element — nothing to add
        if (startIndex > endIndex) {
            return 0;
        }
        // Add current element if even, then recurse on the rest
        int currentContribution = 0;
        if (numbers[startIndex] % 2 == 0) {
            currentContribution = numbers[startIndex];
        }
        return currentContribution + sumEven(numbers, startIndex + 1, endIndex);
    }
}
public class CSCI_Assignment3_Main_YashMehra{
    public static void main(String args[]){
        // question 1 - string length
        System.out.println(CSCI_Assignment3_YashMehra.stringLength("Hello"));     // 5
        System.out.println(CSCI_Assignment3_YashMehra.stringLength(""));          // 0
        System.out.println(CSCI_Assignment3_YashMehra.stringLength("A"));         // 1
        System.out.println(CSCI_Assignment3_YashMehra.stringLength("Hi There!")); // 9
 
        // question 2 - character count
        System.out.println(CSCI_Assignment3_YashMehra.countChar("banana", 'a'));  // 3
        System.out.println(CSCI_Assignment3_YashMehra.countChar("hello", 'z'));   // 0
        System.out.println(CSCI_Assignment3_YashMehra.countChar("", 'a'));        // 0
        System.out.println(CSCI_Assignment3_YashMehra.countChar("aaaa", 'a'));    // 4
 
        // question 3 - max in array
        int[] mixedNumbers = {1, 3, 2, 9, 4};
        int[] singleNumber = {7};
        int[] negativeNumbers = {-5, -3, -1, -4};
        int[] duplicateNumbers = {6, 6, 6};
        System.out.println(CSCI_Assignment3_YashMehra.max(mixedNumbers, 0, mixedNumbers.length - 1));       // 9
        System.out.println(CSCI_Assignment3_YashMehra.max(singleNumber, 0, singleNumber.length - 1));       // 7
        System.out.println(CSCI_Assignment3_YashMehra.max(negativeNumbers, 0, negativeNumbers.length - 1)); // -1
        System.out.println(CSCI_Assignment3_YashMehra.max(duplicateNumbers, 0, duplicateNumbers.length - 1)); // 6
 
        // question 4 - digit count in large integer
        System.out.println(CSCI_Assignment3_YashMehra.countDigit("312458713476217354872163548721", '8')); // 3
        System.out.println(CSCI_Assignment3_YashMehra.countDigit("312458713476217354872163548721", '9')); // 0
        System.out.println(CSCI_Assignment3_YashMehra.countDigit("5005", '5'));   // 2
        System.out.println(CSCI_Assignment3_YashMehra.countDigit("-1221", '2'));  // 2
 
        // question 5 - string reversal
        System.out.println(CSCI_Assignment3_YashMehra.reverseString("Hello"));   // olleH
        System.out.println(CSCI_Assignment3_YashMehra.reverseString(""));        // (empty)
        System.out.println(CSCI_Assignment3_YashMehra.reverseString("racecar")); // racecar
        System.out.println(CSCI_Assignment3_YashMehra.reverseString("Z"));       // Z
 
        // question 6 - sum of evens
        int[] mixedEvenOdd = {1, 2, 3, 4, 5, 6};
        int[] allOdd = {1, 3, 5, 7};
        int[] allEven = {2, 4, 6, 8};
        int[] negativeEvens = {-2, -4, 6, 3};
        System.out.println(CSCI_Assignment3_YashMehra.sumEven(mixedEvenOdd, 0, mixedEvenOdd.length - 1));   // 12
        System.out.println(CSCI_Assignment3_YashMehra.sumEven(allOdd, 0, allOdd.length - 1));               // 0
        System.out.println(CSCI_Assignment3_YashMehra.sumEven(allEven, 0, allEven.length - 1));             // 20
        System.out.println(CSCI_Assignment3_YashMehra.sumEven(negativeEvens, 0, negativeEvens.length - 1)); // 0
    }
}
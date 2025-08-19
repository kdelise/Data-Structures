/**
 * PalindromeChecker.java
 * 
 * This class checks if an input string is a valid palindrome.
 * It works with any implementation of StackInterface<String>.
 * 
 * @author Kadie Jenkins
 * @version Moday, June 23, 2025
 */

  /**
     * Checks whether a given string is a palindrome using a stack.
     * This method uses only letters and ignores case.
     *
     * @param str the input string
     * @return true if the string is a palindrome, false otherwise
     */

import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to check for palindrome: ");
        String input = scanner.nextLine();

        if (isPalindrome(input)) {
            System.out.println("\"" + input + "\" is a palindrome.");
        } else {
            System.out.println("\"" + input + "\" is NOT a palindrome.");
        }

        scanner.close();
    }

  
    public static boolean isPalindrome(String str) {
        StackInterface<Character> stack = new LinkedStack<>();

        StringBuilder cleanStr = new StringBuilder();

        for (char ch : str.toCharArray()) {
            if (Character.isLetter(ch)) {
                ch = Character.toLowerCase(ch);
                cleanStr.append(ch);
                stack.push(ch);
            }
        }

        for (int i = 0; i < cleanStr.length(); i++) {
            if (cleanStr.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }
}

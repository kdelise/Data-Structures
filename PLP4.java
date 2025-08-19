	import java.util.Scanner;

/**
 * This program demonstrates recursive methods to display characters
 * and get valid user input between 1 and 10.
 * @author Kadie Jenkins
 * @version Moday, June 30, 2025
 */

	    /**
	     * Displays a given character the specified number of times on one line using recursion.
	     * @param ch  The character to display
	     * @param count  The number of times to display the character
	     */
	    public static void displayRowOfCharacters(char ch, int count) {
	        if (count <= 0) {
	            System.out.println();
	        } else {
	            System.out.print(ch);
	            displayRowOfCharacters(ch, count - 1);
	        }
	    }

	    /**
	     * Asks the user to enter an integer between 1 and 10 (inclusive).
	     * If the input is out of range, recursively asks for new input until valid.
	     * @return  A valid integer between 1 and 10 inclusive
	     */
	    public static int getValidInput() {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter an integer between 1 and 10: ");
	        int input = scanner.nextInt();

	        if (input >= 1 && input <= 10) {
	            return input;
	        } else {
	            System.out.println("Invalid input. Please try again.");
	            return getValidInput();
	        }
	    }

	    public static void main(String[] args) {
	        displayRowOfCharacters('*', 5);

	        int validNumber = getValidInput();
	        System.out.println("You entered: " + validNumber);
	    }
	}

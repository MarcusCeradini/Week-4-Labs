import java.util.Scanner;

public class NumberManipulator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Prompt the user to enter a decimal number
        // Store the input in a variable
        System.out.print("Enter a decimal number: ");
        double user_input = input.nextDouble();

        // Print the smallest integer greater than or equal to the number
        // Using ceil
        System.out.println("The smallest integer greater than or equal to " + user_input + " is " + (int)Math.ceil(user_input));

        // Print the largest integer less than or equal to the number
        // Use floor
        System.out.println("The largest integer less than or equal to " + user_input + " is " + (int)Math.floor(user_input));

        // Print the integer that is closest to the number (ties go to even)
        // For negatives use rint
        System.out.println("The integer that is closest to " + user_input + " is " + (int)Math.rint(user_input));

        // Print the integer closest to the number (standard rounding)
        // Use round
        System.out.println("The integer closest to " + user_input + " is " + (int)Math.round(user_input));

        // BONUS:
        // Cast the number to an int and print the character it represents
        char Character = (char) (int) (user_input);
        System.out.println("Your number as a character is: " + Character);

        // Add 1 to that number and print the next character
        System.out.println("The character after the one you have is: " + ++Character);

        // Format a summary table using formatted output
        System.out.printf("ceil  | %d\n", (int)Math.ceil(user_input));
        System.out.printf("floor | %d\n", (int)Math.floor(user_input));
        System.out.printf("rint  | %d\n", (int)Math.rint(user_input));
        System.out.printf("round | %d\n", (int)Math.round(user_input));
        System.out.printf("char  | %d\n", (int) (char) (user_input));

    }
}

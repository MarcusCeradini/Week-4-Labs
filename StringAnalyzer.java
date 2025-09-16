import java.util.Scanner;

public class StringAnalyzer {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user to enter a full sentence
        // Store the sentence in a String variable

        System.out.print("Enter a sentence: ");
        String user_input = input.nextLine();

        // Print the number of characters in the sentence
        // Print the first and last characters
        //Use length and CharAt

        //Length
        System.out.println("The number of characters in the sentence is: " + user_input.length());
        //CharAt 0
        System.out.println("The first character of the sentence is: " + user_input.charAt(0));
        // Can't use CharAt -1 so length-1
        System.out.println("The last character of the sentence is: " + user_input.charAt((user_input.length()-1)));

        // Print the sentence with whitespace removed from both ends
        // Print the sentence in all uppercase
        // Print the sentence in all lowercase
        // Use trim, toUpperCase, and toLowerCase

        //trim
        System.out.println("The sentence with whitespace removed looks like this: " + user_input.trim());
        //Add !s to the next line
        user_input = user_input.concat(("!!!"));
        //Sets everything to uppercase
        System.out.println("The sentence in all uppercase would look like: " + user_input.toUpperCase());
        //Convert back to normal
        user_input = user_input.concat((""));
        //sets everything to lowercase
        System.out.println("The sentence in all lowercase would look like: " + user_input.toLowerCase());

        // Prompt the user to enter a single character
        // Determine if it is a letter, digit, or neither
        // If it's a letter, check if it's uppercase or lowercase
        // Print the decimal code of the character

        //Prompt user for single character
        System.out.print("Enter a single character: ");
        String user_string = input.nextLine();
        char user_char = user_string.charAt(0);

        // use isletterordigit
        System.out.println("The character you inputted is either a letter or number: " + Character.isLetterOrDigit(user_char));

        //Use isUpperCase and isLowerCase
        if (Character.isUpperCase(user_char)){
            System.out.println("The character is uppercase");
        } else if (Character.isLowerCase(user_char)) {
            System.out.println("The character is lowercase");
        } else {
            System.out.println("This is not a letter");
        }

        //Cast to int
        int intValue = user_char;
        System.out.println("The integer value for the character is: " + intValue);

        // BONUS:
        // Prompt the user for a substring to search for
        // Display the index of the first occurrence or -1 if not found

        //Actually put input
        System.out.print("Enter a substring you would like to search for in your sentence: ");
        String substring = input.nextLine();
        System.out.println(user_input.indexOf(substring));
    }
}

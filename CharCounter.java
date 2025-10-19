import java.util.Scanner;

/**
 * This class asks for a string and then asks the user to select a character to be assesed. Then it counts
 * how many of that character exists in the string.
 *
 * @author Arturo Rivera Jr.
 * @since 10/7/2025
 * @version v1.0
 */

public class CharCounter {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // Read string
        System.out.print("Enter a String: ");
        String phrase = keyboard.nextLine();

        // Read character to assess
        System.out.print("Enter the char to be assessed: ");
        String input = keyboard.nextLine().trim();
        char target = input.charAt(0);

        int count = 0;

        // Loop through each character
        for (int i = 0; i < phrase.length(); i++) {
            if (phrase.charAt(i) == target) {
                count++;
            }
        }

        System.out.println("In the phrase: " + phrase);
        System.out.println("There are " + count + " " + target + "'s");

        keyboard.close();
    }
}
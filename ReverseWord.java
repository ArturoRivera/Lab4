import java.util.Scanner;

/**
 * This class takes a string and moves the first character to the end of the word, then it checks to see if the
 * word remained the same after moving it around.
 *
 * @author Arturo Rivera Jr.
 * @since 10/7/2025
 * @version v1.0
 */

public class ReverseWord {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String again;

        do {
            System.out.print("Enter words separated by a space ending with the word quit: ");

            // Use Scanner to read each word
            while (true) {
                String word = keyboard.next();

                if (word.equalsIgnoreCase("quit")) {
                    break;
                }

                // Move first letter to the end
                String moved = word.substring(1) + word.charAt(0);

                // Reverse
                String reversed = "";
                for (int i = moved.length() - 1; i >= 0; i--) {
                    reversed += moved.charAt(i);
                }

                // Check the conditions
                if (reversed.equalsIgnoreCase(word)) {
                    System.out.println(word + " works");
                } else {
                    System.out.println(word + " does not work");
                }
            }

            System.out.print("Enter yes to process another line? ");
            again = keyboard.next();

        } while (again.equalsIgnoreCase("yes"));

        keyboard.close();
    }
}
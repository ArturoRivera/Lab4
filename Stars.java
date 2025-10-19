import java.util.Scanner;

/**
 * This class creates a diamond pattern with a width that is based on the number that the user enters.
 * If the number is even, it will round up to the next odd number so that it makes the right diamond.
 *
 * @author Arturo Rivera Jr.
 * @since 10/7/2025
 * @version v1.0
 */

public class Stars {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter max width: ");
        int width = keyboard.nextInt();

        // If number is even round to next odd
        if (width % 2 == 0) {
            width = width + 1;
        }

        int line, spaces, stars;
        int topLines = (width + 1) / 2;        // Number of lines in the top half
        int startSpaces = (width - 1) / 2;     // Spaces on the first line

        // Top Half
        for (line = 1, spaces = startSpaces; line <= topLines; line++, spaces--) {
            for (int i = 1; i <= spaces; i++) { 
                System.out.print(" ");
            }
            for (stars = 1; stars <= line * 2 - 1; stars++) {
                System.out.print("*");
            }
            System.out.println("");
        }

        // Bottom Half
        for (line = topLines - 1, spaces = 1; line > 0; line--, spaces++) {
            for (int i = 1; i <= spaces; i++) {
                System.out.print(" ");
            }
            for (stars = 1; stars <= line * 2 - 1; stars++) {
                System.out.print("*");
            }
            System.out.println("");
        }

        keyboard.close();
    }
}
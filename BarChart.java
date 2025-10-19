import java.util.Random;

/**
 * This class generates three random numbers and then creates a bar chart that has one star for every
 * 100s in the randomly generated number.
 *
 * @author Arturo Rivera Jr.
 * @since 10/7/2025
 * @version v1.0
 */

public class BarChart {
    public static void main(String[] args) {
        Random rand = new Random();

        // Generate three random numbers
        int num1 = rand.nextInt(1000);
        int num2 = rand.nextInt(1000);
        int num3 = rand.nextInt(1000);

        // Top Half
        System.out.println("Number 1 is: " + num1);
        System.out.println("Number 2 is: " + num2);
        System.out.println("Number 3 is: " + num3);

        // Bottom Half
        System.out.println("NUMBER BAR CHART");

        // Number 1
        System.out.print("Number 1: ");
        if (num1 < 100) {
            System.out.println("<100 no stars");
        } else {
            for (int i = 1; i <= num1 / 100; i++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Number 2
        System.out.print("Number 2: ");
        if (num2 < 100) {
            System.out.println("<100 no stars");
        } else {
            for (int i = 1; i <= num2 / 100; i++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // Number 3
        System.out.print("Number 3: ");
        if (num3 < 100) {
            System.out.println("<100 no stars");
        } else {
            for (int i = 1; i <= num3 / 100; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
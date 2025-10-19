import java.util.Scanner;

/**
 * This class asks for a number a number and either the letter C or F and it converts the number into the
 * approporiate temperature. We also check to make sure the user is entering valid inputs.
 * 
 * @author Arturo Rivera Jr.
 * @since 10/7/2025
 * @version v1.0
 */

public class Temperature {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String again;
        
        do {  
            double number;
            char letter;
            
            System.out.println("Enter a whole number, a space, and C or F (ie 100 F converts to Cels): ");
            number = keyboard.nextDouble();
            letter = keyboard.next().charAt(0);

            // While pit to wait for a valid input
            while (letter != 'f' && letter != 'F' && letter != 'c' && letter != 'C') {
                System.out.print("Enter C to convert to F or vice versa: ");
                letter = keyboard.next().charAt(0);
            }

            // Temperature Conversion
            if (letter == 'f' || letter == 'F') {
                double celsius = (number - 32) * 5 / 9;
                System.out.printf("%.1fF converted is: %.1fC\n", number, celsius);
            } else {
                double fahrenheit = (number * 9 / 5) + 32;
                System.out.printf("%.1fC converted is: %.1fF\n", number, fahrenheit);
            }

            // Prompt to run again
            System.out.print("Do you want to calculate another temperature? If so, enter yes otherwise no: ");
            again = keyboard.next();
            
        } while (again.equalsIgnoreCase("yes")); 
        
        keyboard.close();
    }
}
import java.util.Scanner;
public class Q6 {
    public static void generateException(String input) {
        // Intentionally set invalid indices: start > end
        String result = input.substring(5, 3); // This will throw IllegalArgumentException
        System.out.println("Substring result: " + result);
    }

    public static void handleException(String input) {
        try {
            String result = input.substring(5, 3);
            System.out.println("Substring result: " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught an IllegalArgumentException!");
            System.out.println("Message: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught a generic RuntimeException!");
            System.out.println("Message: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String userInput = input.nextLine();

        // Step 1: Call the method that causes the exception
        // Uncomment the next line to see the program crash due to unhandled exception
        // generateException(userInput);

        // Step 2: Call the method that handles the exception safely
        handleException(userInput);
    }
}

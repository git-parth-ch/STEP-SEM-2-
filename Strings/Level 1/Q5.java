import java.util.Scanner;

public class Q5 {
    public static void generateException(String input) {
        // Trying to access character beyond string length
        System.out.println("Accessing character at index 10: " + input.charAt(10));
    }

    public static void handleException(String input) {
        try {
            // Attempt to access an invalid index
            System.out.println("Accessing character at index 10: " + input.charAt(10));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Caught a StringIndexOutOfBoundsException!");
            System.out.println("Exception message: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a string: ");
        String userInput = input.nextLine();

        // Step 1: Call the method that causes the exception
        // Uncomment to see the exception
        // generateException(userInput); // This will crash if input length <= 10

        // Step 2: Call the method that handles the exception safely
        handleException(userInput);
    }
}

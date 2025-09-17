public class Q4 {

    public static void generateException() {
        String text = null; // text is initialized to null
        // This will throw NullPointerException
        System.out.println("Text length: " + text.length());
    }

    // Method that handles NullPointerException using try-catch
    public static void handleException() {
        String text = null; // text is still null
        try {
            // This may throw a NullPointerException
            System.out.println("Text length: " + text.length());
        } catch (NullPointerException e) {
            System.out.println("Caught a NullPointerException!");
            System.out.println("Exception message: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Step 1: Uncomment the next line to see the exception occur
        // generateException(); // This will crash the program

        // Step 2: Now call the method that handles the exception safely
        handleException(); // This will catch and handle the exception
    }
}

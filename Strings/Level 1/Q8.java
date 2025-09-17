import java.util.Scanner;
public class Q8 {
    static String[] names = {"Alice", "Bob", "Charlie", "Diana"};

    public static void generateException(int index) {
        System.out.println("Accessing name at index " + index + ": " + names[index]);
    }

    public static void handleException(int index) {
        try {
            System.out.println("Accessing name at index " + index + ": " + names[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught an ArrayIndexOutOfBoundsException!");
            System.out.println("Message: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught a generic RuntimeException!");
            System.out.println("Message: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an index to access (0 to " + (names.length - 1) + "): ");
        int userIndex = input.nextInt();
        handleException(userIndex);
    }
}

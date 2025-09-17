import java.util.Scanner;
public class Q1 {
    public static int getStringLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count); // Access each character
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // Exception is thrown when count exceeds the actual length
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.next(); // Takes input until first space

        int customLength = getStringLength(input);

        int builtInLength = input.length();

        System.out.println("Length using custom method: " + customLength);
        System.out.println("Length using built-in method: " + builtInLength);
    }
}

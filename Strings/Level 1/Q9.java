import java.util.Scanner;
public class Q9 {
    public static String convertToUpper(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32); // Convert to uppercase using ASCII
            }
            result.append(ch);
        }

        return result.toString();
    }

    public static boolean compareStrings(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }

        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String userInput = input.nextLine();

        // Built-in conversion
        String builtInUpper = userInput.toUpperCase();

        // Manual conversion
        String manualUpper = convertToUpper(userInput);

        // Compare both results
        boolean areEqual = compareStrings(builtInUpper, manualUpper);

        // Display results
        System.out.println("Built-in toUpperCase(): " + builtInUpper);
        System.out.println("Manual conversion     : " + manualUpper);
        System.out.println("Are both results equal? " + areEqual);
    }
}

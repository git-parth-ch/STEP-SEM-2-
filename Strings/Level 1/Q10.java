import java.util.Scanner;
public class Q10 {
    public static String convertToLower(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32); // ASCII logic: 'A' (65) + 32 = 'a' (97)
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


        String builtInLower = userInput.toLowerCase();


        String manualLower = convertToLower(userInput);

        boolean areEqual = compareStrings(builtInLower, manualLower);

        System.out.println("Built-in toLowerCase(): " + builtInLower);
        System.out.println("Manual conversion      : " + manualLower);
        System.out.println("Are both results equal? " + areEqual);
    }
}

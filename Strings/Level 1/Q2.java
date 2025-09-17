import java.util.Scanner;
public class Q2 {
    public static String customSubstring(String text, int start, int end) {
        StringBuilder result = new StringBuilder();

        for (int i = start; i < end && i < text.length(); i++) {
            result.append(text.charAt(i));
        }

        return result.toString();
    }

    public static boolean compareWithCharAt(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the original string: ");
        String text = input.next();

        System.out.print("Enter start index: ");
        int start = input.nextInt();

        System.out.print("Enter end index: ");
        int end = input.nextInt();

        String manualSubstring = customSubstring(text, start, end);

        String builtInSubstring = text.substring(start, end);

        boolean isSame = compareWithCharAt(manualSubstring, builtInSubstring);

        System.out.println("Manual substring using charAt(): " + manualSubstring);
        System.out.println("Built-in substring(): " + builtInSubstring);
        System.out.println("Are both substrings equal (char-by-char comparison)? " + isSame);

        input.close();
    }
}

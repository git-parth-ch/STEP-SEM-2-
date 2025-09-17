import java.util.Scanner;

public class CaseConversion {

    public static char toUpper(char ch) {
        if (ch >= 'a' && ch <= 'z') {
            return (char)(ch - 32);
        }
        return ch;
    }

    public static char toLower(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            return (char)(ch + 32);
        }
        return ch;
    }

    public static String toUpperCase(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) sb.append(toUpper(text.charAt(i)));
        return sb.toString();
    }

    public static String toLowerCase(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) sb.append(toLower(text.charAt(i)));
        return sb.toString();
    }

    public static String toTitleCase(String text) {
        StringBuilder sb = new StringBuilder();
        boolean startWord = true;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == ' ') {
                sb.append(ch);
                startWord = true;
            } else if (startWord) {
                sb.append(toUpper(ch));
                startWord = false;
            } else {
                sb.append(toLower(ch));
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = sc.nextLine();

        String upper = toUpperCase(input);
        String lower = toLowerCase(input);
        String title = toTitleCase(input);

        System.out.printf("\n%-15s%-30s\n", "Conversion", "Result");
        System.out.println("-------------------------------------------------");
        System.out.printf("%-15s%-30s\n", "Uppercase", upper);
        System.out.printf("%-15s%-30s\n", "Lowercase", lower);
        System.out.printf("%-15s%-30s\n", "Title Case", title);

        sc.close();
    }
}

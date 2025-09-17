import java.util.Scanner;
public class Q7 {
    public static int[] findTrimIndexes(String text) {
        int len = 0;
        try {
            while (true) {
                text.charAt(len);
                len++;
            }
        } catch (IndexOutOfBoundsException e) {
            
        }

        int start = 0;
        while (start < len && text.charAt(start) == ' ') {
            start++;
        }

        int end = len - 1;
        while (end >= 0 && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    public static String customSubstring(String text, int start, int end) {
        StringBuilder result = new StringBuilder();
        for (int i = start; i <= end; i++) {
            result.append(text.charAt(i));
        }
        return result.toString();
    }

    public static boolean compareStrings(String str1, String str2) {
        int len1 = 0, len2 = 0;

        try {
            while (true) {
                str1.charAt(len1);
                len1++;
            }
        } catch (IndexOutOfBoundsException e) {}

        try {
            while (true) {
                str2.charAt(len2);
                len2++;
            }
        } catch (IndexOutOfBoundsException e) {}

        if (len1 != len2) return false;

        for (int i = 0; i < len1; i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string with leading and trailing spaces:");
        String input = sc.nextLine();

        int[] indexes = findTrimIndexes(input);
        String customTrimmed = customSubstring(input, indexes[0], indexes[1]);
        String builtInTrimmed = input.trim();

        System.out.println("\nCustom Trimmed String: '" + customTrimmed + "'");
        System.out.println("Built-in Trimmed String: '" + builtInTrimmed + "'");

        boolean isSame = compareStrings(customTrimmed, builtInTrimmed);
        System.out.println("Do both results match? " + isSame);
    }
}

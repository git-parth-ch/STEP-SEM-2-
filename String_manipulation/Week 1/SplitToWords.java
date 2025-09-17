java.util.Scanner;
import java.util.Arrays;

public class SplitToWords {

   
    public static int countStrLen(String str) {
        int i = 0;
        try {
            while (true) {
                str.charAt(i);
                i++;
            }
        } catch (Exception e) {
            return i;
        }
    }

    public static int countWords(String str) {
        int len = countStrLen(str);
        int words = 1;
        for (int i = 0; i < len; i++) {
            if (str.charAt(i) == ' ') {
                words++;
            }
        }
        return words;
    }

    public static String[] splitWords(String str) {
        int numWords = countWords(str);
        String[] words = new String[numWords];
        int len = countStrLen(str);
        int wordIndex = 0;
        StringBuilder wordBuilder = new StringBuilder();
       
        for (int i = 0; i < len; i++) {
            char c = str.charAt(i);
            if (c == ' ') {
                if (wordBuilder.length() > 0) {
                    words[wordIndex++] = wordBuilder.toString();
                    wordBuilder.setLength(0);
                }
            } else {
                wordBuilder.append(c);
            }
        }
       
        if (wordBuilder.length() > 0) {
            words[wordIndex] = wordBuilder.toString();
        }
       
        return words;
    }

    public static boolean compareArrays(String[] arr1, String[] arr2) {
        return Arrays.equals(arr1, arr2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string to be split: ");
        String str = sc.nextLine();

        String[] userSplit = splitWords(str);

        String[] builtInSplit = str.split("\\s+");

        boolean isEqual = compareArrays(userSplit, builtInSplit);

        System.out.println("User-defined split result: " + Arrays.toString(userSplit));
        System.out.println("Built-in split result: " + Arrays.toString(builtInSplit));
        System.out.println("Are the results the same? " + isEqual);

        sc.close();
    }
}

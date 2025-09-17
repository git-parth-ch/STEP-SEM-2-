import java.util.Scanner;
public class Q7 {

    public static boolean isPalindromeIterative(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;  
            }
            start++;
            end--;
        }
        return true;  
    }

    public static boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) {
            return true;
        }


        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }
        return isPalindromeRecursive(text, start + 1, end - 1);
    }
    public static boolean isPalindromeByReversal(String text) {
        String reversed = reverseString(text);

        return text.equals(reversed);
    }

    public static String reverseString(String text) {
        StringBuilder reversed = new StringBuilder();

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));  
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        boolean resultIterative = isPalindromeIterative(input);
        System.out.println("Palindrome check (Iterative): " + resultIterative);

        boolean resultRecursive = isPalindromeRecursive(input, 0, input.length() - 1);
        System.out.println("Palindrome check (Recursive): " + resultRecursive);

        boolean resultReversal = isPalindromeByReversal(input);
        System.out.println("Palindrome check (By Reversal): " + resultReversal);
    }
}

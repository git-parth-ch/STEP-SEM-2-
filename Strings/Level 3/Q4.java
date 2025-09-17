import java.util.Scanner;
public class Q4 {
    public static String[][] findCharacterFrequency(String text) {
        int[] frequency = new int[256]; 
 
        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            frequency[currentChar]++;
        }
        String[][] result = new String[256][2];
        int index = 0;

        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                result[index][0] = String.valueOf((char) i); // Store character
                result[index][1] = String.valueOf(frequency[i]); // Store frequency
                index++;
            }
        }

        String[][] finalResult = new String[index][2];
        System.arraycopy(result, 0, finalResult, 0, index);
        return finalResult;
    }

    public static void displayFrequency(String[][] result) {
        System.out.println("Character | Frequency");
        System.out.println("-----------------------");
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "        | " + result[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        String[][] result = findCharacterFrequency(input);
        displayFrequency(result);
    }
}

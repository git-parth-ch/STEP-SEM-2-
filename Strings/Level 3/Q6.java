import java.util.Scanner;
public class Q6 {
    public static String[] findCharacterFrequency(String text) {
        char[] characters = text.toCharArray();  
        int[] frequency = new int[characters.length];  
        String[] result = new String[characters.length];  

        for (int i = 0; i < characters.length; i++) {
            if (characters[i] == '0') {
                continue;
            }

            frequency[i] = 1;

            for (int j = i + 1; j < characters.length; j++) {
                if (characters[i] == characters[j]) {
                    frequency[i]++;
                    characters[j] = '0';  
                }
            }

            if (characters[i] != '0') {
                result[i] = characters[i] + ": " + frequency[i];
            }
        }

        return result;
    }

    public static void displayFrequency(String[] result) {
        System.out.println("Character | Frequency");
        System.out.println("-----------------------");
        for (String s : result) {
            if (s != null) {
                System.out.println(s);
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        String[] result = findCharacterFrequency(input);

        displayFrequency(result);
    }
}

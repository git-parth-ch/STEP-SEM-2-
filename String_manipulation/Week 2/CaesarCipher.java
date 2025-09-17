import java.util.Scanner;

public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z')
                sb.append((char)('A' + (ch - 'A' + shift + 26) % 26));
            else if (ch >= 'a' && ch <= 'z')
                sb.append((char)('a' + (ch - 'a' + shift + 26) % 26));
            else
                sb.append(ch);
        }
        return sb.toString();
    }

    public static String decrypt(String text, int shift) {
        return encrypt(text, -shift);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = sc.nextLine();
        System.out.print("Enter shift: ");
        int shift = sc.nextInt();

        String encrypted = encrypt(input, shift);
        String decrypted = decrypt(encrypted, shift);

        System.out.println("\nOriginal : " + input);
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);
        sc.close();
    }
}

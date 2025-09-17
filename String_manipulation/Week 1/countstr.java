import java.util.Scanner;

public class countstr {
    public static int countvowels(String str) {
        int numvowels = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u' ||
                c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U') {
                    numvowels++;
                }
        }
        return numvowels;
    }
    public static int countnonvownoncons(String str) {
        int numnonvownoncons = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == ' ') {
                    numnonvownoncons++;
                }
        }
        return numnonvownoncons;
    }
    public static int countconsonants(String str) {
        int vowels = countvowels(str);
        int nonVowNonCons = countnonvownoncons(str);
        int numconsonants = str.length() - vowels - nonVowNonCons;
        return numconsonants;
    }
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();
       
        int vowels = countvowels(str);
        int consonants = countconsonants(str);
        int nonVowNonCons = countnonvownoncons(str);
       
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
        System.out.println("Number of non-vowel and non-consonant characters: " + nonVowNonCons);
       
        sc.close();
    }
}

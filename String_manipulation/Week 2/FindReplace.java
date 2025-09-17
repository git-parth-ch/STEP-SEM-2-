import java.util.Scanner;
public class FindReplace {
    public static String manualReplace(String text, String find, String replace) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            int pos = text.indexOf(find, i);
            if (pos == -1) { 
                result.append(text.substring(i));
                break;
            }
            result.append(text, i, pos); 
            result.append(replace);      
            i = pos + find.length();     
        }
        return result.toString();
    }
    public static boolean compareReplace(String original, String find, String replace) {
        return original.replace(find, replace).equals(manualReplace(original, find, replace));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter main text: ");
        String text = sc.nextLine();
        System.out.print("Enter substring to find: ");
        String find = sc.nextLine();
        System.out.print("Enter replacement string: ");
        String replace = sc.nextLine();

        String manualResult = manualReplace(text, find, replace);
        String builtInResult = text.replace(find, replace);

        System.out.println("\nManual Replace Result: " + manualResult);
        System.out.println("Built-in Replace Result: " + builtInResult);
        System.out.println("Comparison: " + compareReplace(text, find, replace));

        sc.close();
    }
}

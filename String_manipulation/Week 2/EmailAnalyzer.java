import java.util.*;

public class EmailAnalyzer {

    public static boolean isValid(String email) {
        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dot = email.lastIndexOf('.');
        return at > 0 && at == lastAt && dot > at && dot < email.length() - 1;
    }

    public static String[] extract(String email) {
        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');
        String user = email.substring(0, at);
        String domain = email.substring(at + 1);
        String domainName = email.substring(at + 1, dot);
        String ext = email.substring(dot + 1);
        return new String[]{user, domain, domainName, ext};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of emails: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.printf("\n%-25s%-15s%-15s%-15s%-15s%-10s\n",
                "Email", "Username", "Domain", "DomainName", "Extension", "Valid?");
        System.out.println("------------------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            String email = sc.nextLine();
            boolean valid = isValid(email);
            if (valid) {
                String[] parts = extract(email);
                System.out.printf("%-25s%-15s%-15s%-15s%-15s%-10s\n",
                        email, parts[0], parts[1], parts[2], parts[3], "Yes");
            } else {
                System.out.printf("%-25s%-15s%-15s%-15s%-15s%-10s\n",
                        email, "-", "-", "-", "-", "No");
            }
        }
        sc.close();
    }
}

import java.util.Scanner;

public class stringlength {
    public static int countstrlen (String str) {
        int i=0;
        try {  
            while(true) {
                str.charAt(i);
                i++;
            }
        } catch (Exception e) {
            return i;
        }
    }

    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string to find its length: ");
        String str = sc.nextLine();
        int strlen = countstrlen(str);

       
        System.out.print("The length of the string is: " + strlen);
        sc.close();
       
    }
}

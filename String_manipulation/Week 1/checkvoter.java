import java.util.Scanner;

public class checkvoter {
    public static boolean[] checkelig(int[] age) {
        boolean[] eligible = new boolean[age.length];
        for(int i = 0 ; i < age.length ; i++) {
            if(age[i] >= 18) {
                eligible[i] = true;
            }
            else {
                eligible[i] = false;
            }
        }
        return eligible;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of people: ");
        int n = sc.nextInt();
        int age[] = new int[n];
        System.out.println("Enter the ages of the people: ");
        for (int i = 0 ; i < n ; i++) {
            age[i] = sc.nextInt();
        }
        boolean[] eligibility = checkelig(age);

        System.out.println("Eligibility for voting:");
        System.out.println("-------------------------------------------------");
        System.out.println("|\tIndex\t|\tAge\t|\tElig\t|");
        System.out.println("-------------------------------------------------");
        for (int i = 0; i < n ; i++) {
            System.out.println("|\t" + i + "\t|\t" + age[i] + "\t|\t" + eligibility[i] + "\t|");
        }
        System.out.println("-------------------------------------------------");

        sc.close();
    }
}

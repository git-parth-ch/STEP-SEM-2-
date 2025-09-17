import java.util.Scanner;

public class Performance {

    public static long stringConcat(int n) {
        String s = "";
        long start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) s = s + "x";
        return System.currentTimeMillis() - start;
    }

    public static long stringBuilderConcat(int n) {
        StringBuilder sb = new StringBuilder();
        long start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) sb.append("x");
        return System.currentTimeMillis() - start;
    }

    public static long stringBufferConcat(int n) {
        StringBuffer sb = new StringBuffer();
        long start = System.currentTimeMillis();
        for (int i = 0; i < n; i++) sb.append("x");
        return System.currentTimeMillis() - start;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of iterations: ");
        int n = sc.nextInt();

        long t1 = stringConcat(n);
        long t2 = stringBuilderConcat(n);
        long t3 = stringBufferConcat(n);

        System.out.printf("\n%-20s%-15s\n", "Method", "Time (ms)");
        System.out.println("-----------------------------------");
        System.out.printf("%-20s%-15d\n", "String (+)", t1);
        System.out.printf("%-20s%-15d\n", "StringBuilder", t2);
        System.out.printf("%-20s%-15d\n", "StringBuffer", t3);

        sc.close();
    }
}

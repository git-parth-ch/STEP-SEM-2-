import java.util.Scanner;
public class Q3 {
    public static int maxHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = input.nextInt();
		
        if (n < 2) {
            System.out.println("At least 2 students are required for a handshake.");
        } else {
            
            int result = maxHandshakes(n);
            System.out.println("Maximum number of handshakes possible: " + result);
        }
        
    }
}


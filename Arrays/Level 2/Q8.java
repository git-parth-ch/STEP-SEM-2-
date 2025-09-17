import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter the number of students: ");
        int numStudents = input.nextInt();
        
        double[][] marks = new double[numStudents][3]; // Stores marks for physics, chemistry, maths
        double[] percentages = new double[numStudents];
        String[] grades = new String[numStudents];
        
        for (int i = 0; i < numStudents; i++) {
            System.out.println("Enter marks for student " + (i + 1) + ":");
            
            for (int j = 0; j < 3; j++) {
                String subject = (j == 0) ? "Physics" : (j == 1) ? "Chemistry" : "Maths";
                do {
                    System.out.print(subject + " marks: ");
                    marks[i][j] = input.nextDouble();
                } while (marks[i][j] < 0);
            }
            
            double totalMarks = marks[i][0] + marks[i][1] + marks[i][2];
            percentages[i] = (totalMarks / 300) * 100;
            
            if (percentages[i] >= 90)
                grades[i] = "A+";
            else if (percentages[i] >= 80)
                grades[i] = "A";
            else if (percentages[i] >= 70)
                grades[i] = "B+";
            else if (percentages[i] >= 60)
                grades[i] = "B";
            else if (percentages[i] >= 50)
                grades[i] = "C";
            else
                grades[i] = "F";
        }
        
        System.out.println("\nStudent Details:");
        System.out.printf("%-10s %-10s %-10s %-10s %-12s %-8s\n", "Physics", "Chemistry", "Maths", "Total", "Percentage", "Grade");
        
        for (int i = 0; i < numStudents; i++) {
            double totalMarks = marks[i][0] + marks[i][1] + marks[i][2];
            System.out.printf("%-10.2f %-10.2f %-10.2f %-10.2f %-12.2f %-8s\n", 
                marks[i][0], marks[i][1], marks[i][2], totalMarks, percentages[i], grades[i]);
        }
    }
}

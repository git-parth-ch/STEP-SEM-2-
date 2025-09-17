import java.util.Scanner;
public class rockpaperscissors {
    public static String compchoice() {
        String[] choices = {"r", "p", "s"};
        int randomIndex = (int) (Math.random() * choices.length);
        return choices[randomIndex];
    }
    public static String winner (String user, String comp) {
        if (comp == user) {
            return "It's a tie!";
        } else if ((user.equals("r") && comp.equals("s")) ||
                   (user.equals("p") && comp.equals("r")) ||
                   (user.equals("s") && comp.equals("p"))) {
            return "User";
        } else {
            return "Computer";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter how many games you want to play: ");
        int games = sc.nextInt();
        int i = 0;
        int userScore = 0;
        int compScore = 0;
        int tieScore = 0;
        while (i < games) {
            System.out.println("Enter your choice (Rock, Paper, Scissors): ");
            String user = sc.nextLine();
            String comp = compchoice();
            System.out.println("Computer chose: " + comp);
            String result = winner(user, comp);
            System.out.println("The winner is: " + result);
            if (result.equals("User")) {
                userScore++;
            } else if (result.equals("Computer")) {
                compScore++;
            } else {
                tieScore++;
            }
            i++;
        }
        System.out.println("Final Statistics: ");
        System.out.println("User win rate: " + ((float)userScore / games * 100) + "%");
        System.out.println("Computer win rate: " + ((float)compScore / games * 100) + "%");
        System.out.println("Tie rate: " + ((float)tieScore / games * 100) + "%");

       
       
        sc.close();
    }
}

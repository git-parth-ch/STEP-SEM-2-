import java.util.Scanner;
public class Q9 {
    public static String getComputerChoice() {
        int choice = (int)(Math.random() * 3);
        switch (choice) {
            case 0: return "rock";
            case 1: return "paper";
            default: return "scissors";
        }
    }

    public static String findWinner(String user, String computer) {
        if (user.equals(computer)) return "Draw";

        if ((user.equals("rock") && computer.equals("scissors")) ||
            (user.equals("paper") && computer.equals("rock")) ||
            (user.equals("scissors") && computer.equals("paper"))) {
            return "User";
        } else {
            return "Computer";
        }
    }

    public static String[][] getStatistics(int userWins, int compWins, int totalGames) {
        String[][] stats = new String[2][3];
        stats[0][0] = "User";
        stats[1][0] = "Computer";

        stats[0][1] = String.valueOf(userWins);
        stats[1][1] = String.valueOf(compWins);

        double userPercent = ((double) userWins / totalGames) * 100;
        double compPercent = ((double) compWins / totalGames) * 100;

        stats[0][2] = String.format("%.2f%%", userPercent);
        stats[1][2] = String.format("%.2f%%", compPercent);

        return stats;
    }

    // Display results and statistics
    public static void displayResults(String[][] gameData, String[][] stats) {
        System.out.printf("\n%-10s%-15s%-15s%-10s\n", "Game", "User Choice", "Computer Choice", "Winner");
        System.out.println("----------------------------------------------------------");
        for (int i = 0; i < gameData.length; i++) {
            System.out.printf("%-10s%-15s%-15s%-10s\n", (i + 1), gameData[i][0], gameData[i][1], gameData[i][2]);
        }

        System.out.println("\nSummary Statistics:");
        System.out.printf("%-10s%-15s%-15s\n", "Player", "Wins", "Win %");
        System.out.println("----------------------------------------");
        for (String[] row : stats) {
            System.out.printf("%-10s%-15s%-15s\n", row[0], row[1], row[2]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of games: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        String[][] gameResults = new String[n][3];  
        int userWins = 0;
        int compWins = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("\nGame " + (i + 1) + " - Enter your choice (rock, paper, scissors): ");
            String userChoice = sc.nextLine().toLowerCase();

            while (!userChoice.equals("rock") && !userChoice.equals("paper") && !userChoice.equals("scissors")) {
                System.out.print("Invalid input. Enter rock, paper, or scissors: ");
                userChoice = sc.nextLine().toLowerCase();
            }

            String compChoice = getComputerChoice();
            String winner = findWinner(userChoice, compChoice);

            if (winner.equals("User")) userWins++;
            else if (winner.equals("Computer")) compWins++;

            gameResults[i][0] = userChoice;
            gameResults[i][1] = compChoice;
            gameResults[i][2] = winner;
        }

        String[][] stats = getStatistics(userWins, compWins, n);
        displayResults(gameResults, stats);
    }
}

import java.util.*;
class Game {
    public static String getComputerChoice() {
        int choice = (int) (Math.random() * 3);
        return switch (choice) {
            case 0 -> "rock";
            case 1 -> "paper";
            default -> "scissors";
        };
    }
    public static String determineWinner(String user, String computer) {
        if (user.equals(computer)) {
			return "draw";
		}
        if ((user.equals("rock") && computer.equals("scissors")) || (user.equals("scissors") && computer.equals("paper")) || (user.equals("paper") && computer.equals("rock"))) {
			return "user";
		}
        return "computer";
    }
    public static String[][] getStats(int userWins, int compWins, int total) {
        String[][] stats = new String[2][3];
        stats[0][0] = "User";
        stats[0][1] = String.valueOf(userWins);
        stats[0][2] = String.valueOf((userWins * 100) / total) + "%";
        stats[1][0] = "Computer";
        stats[1][1] = String.valueOf(compWins);
        stats[1][2] = String.valueOf((compWins * 100) / total) + "%";
        return stats;
    }
    public static void display(String[][] results, String[][] stats) {
        System.out.println("Game\tUser\tComputer\tWinner");
        for (int i = 0; i < results.length; i++) {
            System.out.println((i + 1) + "\t" + results[i][0] + "\t" + results[i][1] + "\t" + results[i][2]);
        }
        System.out.println("\nStats:");
        System.out.println("Player\tWins\tWin%");
        for (String[] row : stats) {
            System.out.println(row[0] + "\t" + row[1] + "\t" + row[2]);
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number of games: ");
        int games = input.nextInt();
        input.nextLine();
        String[][] results = new String[games][3];
        int userWins = 0, compWins = 0;
        for (int i = 0; i < games; i++) {
            System.out.print("Enter choice (rock/paper/scissors): ");
            String user = input.nextLine().toLowerCase();
            String computer = getComputerChoice();
            String winner = determineWinner(user, computer);
            if (winner.equals("user")) {
				userWins++;
			}
            else if (winner.equals("computer")) {
				compWins++;
			}
            results[i][0] = user;
            results[i][1] = computer;
            results[i][2] = winner;
        }
        String[][] stats = getStats(userWins, compWins, games);
        display(results, stats);
    }
}

import java.util.Scanner;
public class RPS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Rock Paper Scissors!");
        System.out.println("Enter your choice (rock, paper, or scissors): ");
        String UC = scanner.nextLine();
        if (UC.equals("rock")) {
            System.out.println("You chose rock.");
        } else if (UC.equals("paper")) {
            System.out.println("You chose paper.");
        } else if (UC.equals("scissors")) {
            System.out.println("You chose scissors.");
        } else {
            System.out.println("Invalid choice. Please enter rock, paper, or scissors.");
            
        }
        java.util.Random random = new java.util.Random();
        int computerChoice = random.nextInt(3);
        String computerChoiceString = "";
        if (computerChoice == 0) {
            computerChoiceString = "rock";
        } else if (computerChoice == 1) {
            computerChoiceString = "paper";
        } else if (computerChoice == 2) {
            computerChoiceString = "scissors";
        }
        System.out.println("Computer chose " + computerChoiceString + ".");
        if (UC.equals(computerChoiceString)) {
            System.out.println("It's a tie!");
        } else if ((UC.equals("rock") && computerChoiceString.equals("scissors")) ||
                   (UC.equals("paper") && computerChoiceString.equals("rock")) ||
                   (UC.equals("scissors") && computerChoiceString.equals("paper"))) {
            System.out.println("You win!");
        } else {
            System.out.println("Computer wins!");
        }
        scanner.close();
    }
}
//I win everytime because I am the best at rock paper scissors. hehehehehehehehehehehehehehehehehe.
//decently simple.
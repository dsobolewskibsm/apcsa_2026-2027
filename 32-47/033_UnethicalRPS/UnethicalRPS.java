import java.util.Scanner;
public class UnethicalRPS {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Rock Paper Scissors!");
        System.out.print("Enter your choice (rock(1), paper(2), or scissors(3)): ");
        String UC = scanner.nextLine();
        if (UC.equals("rock") || UC.equals("1")) {
            System.out.println("You chose rock.");
        } else if (UC.equals("paper") || UC.equals("2")) {
            System.out.println("You chose paper.");
        } else if (UC.equals("scissors") || UC.equals("3")) {
            System.out.println("You chose scissors.");
        } else if (UC.equals("4")) {
            System.out.println("Huh");
        } else {
            System.out.println("Invalid choice. Please enter rock, paper, or scissors.");   
        }
        if (UC.equals("1")) {
            System.out.println("Computer chose paper.\n Computer wins!");
        } else if (UC.equals("2")){
            System.out.println("Computer chose scissors.\n Computer wins!");
        } else if (UC.equals("3")) {
            System.out.println("Computer chose rock.\n Computer wins!");
        } else if (UC.equals("4")){
            System.out.println("Wait where did you get that gun, man? Don't point it me, stop it!\n             0                             \\0/\n             |==+--         .               |\n             |                              |\n            / \\                            / \\");
        }
        scanner.close();
    }
}
//I also don't know where he found that gun, but I think he is gonna to shoot me. I scared.
//this was very fun to make.
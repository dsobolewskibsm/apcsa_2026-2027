import java.util.Scanner;
public class BlackJAckOne {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Blackjack!");
        int card1U = (int) (Math.random() * 13) + 1;
        if (card1U > 10) {
            card1U = 10;
        }
        System.out.println("Your first card is: " + card1U);
        int card2U = (int) (Math.random() * 13) + 1;
        if (card2U > 10) {
            card2U = 10;
        }
        System.out.println("Your second card is: " + card2U);
        int card1C = (int) (Math.random() * 13) + 1;
        if (card1C > 10) {
            card1C = 10;
        }
        int totalU = card1U + card2U;
        System.out.println("Your total is: " + totalU);
        System.out.println("The computer's first card is: " + card1C);
        int card2C = (int) (Math.random() * 13) + 1;
        if (card2C > 10) {
            card2C = 10;
        }
        System.out.println("The computer's second card is: " + card2C);
        int totalC = card1C + card2C;
        System.out.println("The computer's total is: " + totalC);
        System.out.println("What would you like to do? (hit/stand)");
        String choice = scanner.nextLine();
        if (choice.equals("hit")) {
            int card3U = (int) (Math.random() * 13) + 1;
            if (card3U > 10) {
                card3U = 10;
            }
            System.out.println("Your third card is: " + card3U);
            totalU += card3U;
            System.out.println("Your new total is: " + totalU);
        } else if (choice.equals("stand")) {
            System.out.println("You chose to stand.");
        } else {
            System.out.println("Invalid choice. Please enter 'hit' or 'stand'.");
        }
        if (totalU > 21) {
            System.out.println("You busted! The computer wins.");
        } else if (totalC > 21) {
            System.out.println("The computer busted! You win.");
        } else if (totalU > totalC) {
            System.out.println("You win!");
        } else if (totalC > totalU) {
            System.out.println("The computer wins!");
        } else {
            System.out.println("It's a tie!");
        }
        scanner.close();
    }
}
//oh, gambling. Wait, GAMBLING! YAAAAAAAAAAAAAY!
//I know how this could get so much more complex.
import java.util.Scanner;
public class SeventeenMoreOrLess {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Seventeen More or Less!");
        System.out.print("Enter a number: ");
        int userNumberone = scanner.nextInt();
        System.out.print("Enter another number: ");
        int userNumberTwo = scanner.nextInt();
        System.out.print("Enter a third number: ");
        int userNumberThree = scanner.nextInt();
        if (userNumberone + 17 == userNumberTwo) {
            System.out.println("The second number is 17 more than the first number.");
        } else if (userNumberone - 17 == userNumberTwo) {
            System.out.println("The second number is 17 less than the first number.");
        } else if (userNumberone + 17 == userNumberThree) {
            System.out.println("The third number is 17 more than the first number.");
        } else if (userNumberone - 17 == userNumberThree) {
            System.out.println("The third number is 17 less than the first number.");
        } else if (userNumberTwo + 17 == userNumberThree) {
            System.out.println("The third number is 17 more than the second number.");
        } else if (userNumberTwo - 17 == userNumberThree) {
            System.out.println("The third number is 17 less than the second number.");
        } else {
            System.out.println("None of the numbers are 17 more or less than each other. IDIOT!");
        }
        scanner.close();
    }
}
//This was easy enough to make.
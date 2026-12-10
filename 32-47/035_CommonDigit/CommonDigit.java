import java.util.Scanner;
public class CommonDigit {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter the first number (from 25-75): ");
        String num1 = scan.nextLine();
        System.out.print("Enter the second number (from 25-75): ");
        String num2 = scan.nextLine();
        if (num1.length() != 2 || num2.length() != 2) {
            System.out.println("Invalid input. Please enter two-digit numbers.");
        }
        if (Integer.parseInt(num1) < 25 || Integer.parseInt(num1) > 75 || Integer.parseInt(num2) < 25 || Integer.parseInt(num2) > 75) {
            System.out.println("Invalid input. Please enter numbers in the range of 25-75.");
        }
        if (!num1.matches("[2-7][5-9]") || !num2.matches("[2-7][5-9]")) {
            System.out.println("Invalid input. Please enter numbers in the range of 25-75.");
        }
        char[] arr = num1.toCharArray();
        char[] arr2 = num2.toCharArray();
        if ((arr[0] == arr2[0]) || (arr[0] == arr2[1]) || (arr[1] == arr2[0]) || (arr[1] == arr2[1])) {
            System.out.println("The numbers have a common digit.");
            if (arr[0] == arr2[0]) {
                System.out.println("The common digit is: " + arr[0]);
            } else if (arr[0] == arr2[1]) {
                System.out.println("The common digit is: " + arr[0]);
            } else if (arr[1] == arr2[0]) {
                System.out.println("The common digit is: " + arr[1]);
            } else if (arr[1] == arr2[1]) {
                System.out.println("The common digit is: " + arr[1]);
            }
        } else {
            System.out.println("The numbers do not have a common digit.");
        }
        scan.close();
    }
}
//This was a bit tricky to make, but i did like finding how to check the characters.
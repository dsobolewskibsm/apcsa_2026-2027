import java.util.Scanner;
public class BasicNestedPractice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a character: ");
        String letter = scanner.nextLine();
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = scanner.nextInt();
        if (rows < 1 || rows > 20 || columns < 1 || columns > 20) {
            System.out.println("Rows and columns must be between 1 and 20.");
        } else if (letter.length() != 1) {
            System.out.println("Please enter a single character.");
        } else {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    if (j == columns - 1) {
                        System.out.print("| " + letter + " |");
                    } else {
                        System.out.print("| " + letter + " ");
                    }
                }
                System.out.println();
            }
        }
        scanner.close();
    }
}
//I like this one, I think it could help make a shop or something for a game.
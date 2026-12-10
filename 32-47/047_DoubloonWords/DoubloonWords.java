import java.util.Scanner;
public class DoubloonWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        for (int i = 0; i <= word.length(); i++) {
            char currentChar = word.charAt(i);
            int count = 0;
            for (int j = 0; j <= word.length(); j++) {
                if (word.charAt(j) == currentChar) {
                    count++;
                }
            }
            if (count != 2) {
                System.out.println("The word is not a doubloon.");
                scanner.close();
                return;
            }
        }
        System.out.println("The word is a doubloon.");
        scanner.close();
    }
}
//This one was kinda fun to do.
import java.util.Scanner;
public class AbcedarianWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();
        for (int i = 0; i < word.length(); i++) {
            if (i == word.length() - 1) {
                break;
            }
            if (word.charAt(i) > word.charAt(i + 1)) {
                System.out.println("The word is not abcedarian.");
                scanner.close();
                return;
            }
        }
        System.out.println("The word is abcedarian.");
        scanner.close();
    }
}
//This one was suprisingly easy once I got the trick.
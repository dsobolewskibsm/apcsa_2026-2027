import java.util.Scanner;

public class SpellingBeeSimulator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Spelling Bee Simulator!");
        System.out.print("Enter a word to spell: ");
        String word = scanner.nextLine();
        System.out.print(word + ". " + word + " is spelled ");
        for (int i = 0; i < word.length(); i++) {
            if (i == word.length() - 1) {
                System.out.print(word.substring(i, i + 1));
            } else {
                System.out.print(word.substring(i, i + 1) + "-");
            }
        }
        System.out.println(".");
        scanner.close();

    }
}
//I like to put in Pneumonoultramicroscopicsilicovolcanoconiosis
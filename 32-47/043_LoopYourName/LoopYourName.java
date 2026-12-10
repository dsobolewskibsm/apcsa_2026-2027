import java.util.Scanner;
public class LoopYourName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        for (int i = 0; i < name.length(); i++) {
            System.out.println(name.substring(i, i + 1));
        }
        scanner.close();
    }
}
//that was surprisingly easy, but also weird
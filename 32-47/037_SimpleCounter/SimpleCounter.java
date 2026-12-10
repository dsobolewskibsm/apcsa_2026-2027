import java.util.Scanner;
public class SimpleCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int count = 0;
        while (count <= number) {
            System.out.println(count);
            count++;
        }
        scanner.close();
    }
}
//Very simple iteration.
import java.util.Scanner;
public class DivisibleInRange {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the start of the range: ");
        int start = scanner.nextInt();
        System.out.print("Enter the end of the range: ");
        int end = scanner.nextInt();
        System.out.print("Enter the number to check divisibility: ");
        int divisor = scanner.nextInt();
        System.out.println("Numbers in the range [" + start + ", " + end + "] that are divisible by " + divisor + ":");
        if (start > end) {
            System.out.println("Invalid range. Start should be less than or equal to end.");
            scanner.close();
            return;
        }
        for (int i = start; i <= end; i++) {
            if (i % divisor == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        scanner.close();
    }
}
//That was pretty simple.
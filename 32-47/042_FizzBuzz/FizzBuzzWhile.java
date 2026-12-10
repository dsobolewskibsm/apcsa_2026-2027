import java.util.Scanner;
public class FizzBuzzWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scan.nextInt();
        int i = 1;
        while (i <= n) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print("FizzBuzz, ");
            } else if (i % 3 == 0) {
                System.out.print("Fizz, ");
            } else if (i % 5 == 0) {
                System.out.print("Buzz, ");
            } else {
                System.out.print(i + ", ");
            }
            i++;
        }
        scan.close();
    }
}
//While loop mania oh no 12fizz4buzzfizz8buzz11fizz13buzzfizz16 (hehehehehehehehehehehehe)
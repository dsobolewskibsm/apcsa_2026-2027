import java.util.Scanner;

public class BigOldMethod {
    public static void main(String[] args) {
        dogInfo();
    }

    public static void dogInfo() {
        String dogName = "";
        String dogBreed = "";
        int dogAge = 0;

        Scanner scan = new Scanner(System.in);

        System.out.println("What's your dog's name?");
        dogName = scan.nextLine();

        System.out.println("What's your dog's breed?");
        dogBreed = scan.nextLine();

        System.out.println("What's your dog's age?");
        dogAge = scan.nextInt();

        scan.close();
        
        System.out.println("So you've got a " + dogBreed + " named " + dogName + " who is " + dogAge + " years old? Cool.");
        /*
        Is this really better than just calling it in main? I'd argue no.
        */
    }
}

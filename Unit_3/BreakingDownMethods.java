import java.util.Scanner;

public class BreakingDownMethods {
    public static void main(String[] args) {

        /*
        No, I am not closing the scanners below, as would be proper formatting. The reason I am not doing this is
        complicated, and has to do with how I'm breaking apart the methods to show you the concept of breaking down
        methods. Had I introduced this concept later in the chapter, I could do this in what I would call a proper
        manner, but we need more dependent knowledge which I haven't introduced yet.
        
        Pray, forgive me.
        */

        dogInfo();
    }

    public static String queryDogName() {
        String dogNameFromUser = "";
        Scanner dogNameScanner = new Scanner(System.in);

        System.out.println("What's your dog's name?");
        dogNameFromUser = dogNameScanner.nextLine();

        return dogNameFromUser;
    }

     public static String queryDogBreed() {
        String dogBreedFromUser = "";
        Scanner dogBreedScanner = new Scanner(System.in);

        System.out.println("What's your dog's breed?");
        dogBreedFromUser = dogBreedScanner.nextLine();

        return dogBreedFromUser;
    }

    public static int queryDogAge() {
        int dogAgeFromUser = 0;
        Scanner dogAgeScanner = new Scanner(System.in);

        System.out.println("What's your dog's age?");
        dogAgeFromUser = dogAgeScanner.nextInt();

        return dogAgeFromUser;
    }

    public static void dogInfo() {
        String dogName = "";
        String dogBreed = "";
        int dogAge = 0;
        
        dogName = queryDogName();

        dogBreed = queryDogBreed();
        
        dogAge =  queryDogAge();

        System.out.println("So you've got a " + dogBreed + " named " + dogName + " who is " + dogAge + " years old? Cool.");
        /*
        Note - I would like to break this down even further, but we need addtional concepts that have not yet
        been introduced to this properly. Again, I beg forgiveness. 
        */
    }
}

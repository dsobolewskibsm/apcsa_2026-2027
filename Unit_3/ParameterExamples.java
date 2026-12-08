public class ParameterExamples {
    public static void main(String[] args) {
        dogName("Steven");
        dogNameBreed("John Wick's Dog", "Dead");
        dogNameBreedAge("Scooby", "Great Dane", 67);
    }

    public static void dogName(String name) {
        System.out.println("This dog's name is " + name + ".");
    }
    
    public static void dogNameBreed(String name, String breed) {
        System.out.println("This " + breed + "'s name is " + name + ".");
    }

    public static void dogNameBreedAge(String name, String breed, int age) {
        System.out.println("This " + breed + "'s name is " + name + " and they are " + age + ".");
    }
}
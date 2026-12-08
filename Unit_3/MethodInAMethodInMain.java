public class MethodInAMethodInMain {
    public static void main(String[] args) {
        thirdMethodToCall();
        secondMethodToCall();
        firstMethodToCall();
        System.out.println("This is printed from the main method");
    }

    public static void firstMethodToCall(){
        System.out.println("This is printed from the first method");
    }

    public static void secondMethodToCall(){
        firstMethodToCall();
        System.out.println("This is printed from the second method");
    }

    public static void thirdMethodToCall(){
        secondMethodToCall();
        System.out.println("This is printed from the third method");
    }
}
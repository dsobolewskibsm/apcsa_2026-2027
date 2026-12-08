public class ContinueSample {
    public static void main(String[] args) {
        for(int i = 0; i < 10; i++) {
            if (true) {
                System.out.println(i);
                continue;
            }
            System.out.println("after continue");
        }
    }
}

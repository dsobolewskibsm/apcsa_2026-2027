public class DiceSample {
    public static void main(String[] args) {
        // double DTwenty = Math.random();
    
        boolean isTwenty = false;
        
        int DTwenty = 0;
        int count = 0;

        while(!(isTwenty)) {
            DTwenty = (int) (Math.random() * 20) + 1;
            count++;

            if(DTwenty == 20) {
                isTwenty = true;
            }
        }

        System.out.println(DTwenty);
        System.out.println("Tries: " + count);
    }
}

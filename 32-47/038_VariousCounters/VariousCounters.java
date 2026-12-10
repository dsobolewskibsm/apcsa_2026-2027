public class VariousCounters {
    public static void main(String[] args) {
        int count = 0;
        System.out.println("First counter");
        while (count <= 100) {
            if (count % 2 == 0){
                System.out.println(count);
                count++;
            } else {
                count++;
            }
        }
        System.out.println("Next counter");
        count = 103426;
        while (count <= 2000007) {
            if (count % 76 == 0){
                System.out.println(count);
                count++;
            } else {
                count++;
            }
        
    }
        System.out.println("Next counter");
        count = 1000;
        while (count <= 2000) {
            System.out.println(count);
            count += 7;
            System.out.println(count);
            count -= 3;
            System.out.println(count);
            count += 11;
            System.out.println(count);
            count -= 2;
        }
}
}
//Still pretty simple iterations.
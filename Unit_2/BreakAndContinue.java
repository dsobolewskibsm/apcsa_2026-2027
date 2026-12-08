public class BreakAndContinue {
    public static void main(String[] args) {
        int statementExecutionCount = 10;
        int breakCounter = 0;

        /* Break example */

        // while(true) {
        //     breakCounter++;
        //     if(breakCounter > 10) {
        //         break;
        //     }

        //     System.out.println(breakCounter);
        // }

        /* Continue example */
        for (int i = 1; i < statementExecutionCount; i++) 
        {
            if(i % 2 == 0) {
                continue;
            }
            else {
                System.out.println(i);
            }
        }
    }
}
public class NestedForLoops
{
    public static void main(String[] args)
    {
        int row = 10;
        int column = 5;

        for(int i = 0; i < row; i++)
        {
            for(int j = 0; j < column; j++)
            {
                System.out.print(i + " " + j + "|");
            }
            System.out.println("");
        }
    }
}
public class StringLoopingBasics
{
    public static void main(String[] args)
    {

        //Variables for examples

        String animal = "badger";

        String typingSentence = "The quick brown fox jumped over the lazy dog.";

        //* .length() common use example. */

        // for(int i = 0; i < animal.length(); i++)
        // {
        //     System.out.println(animal.substring(i, i+1));
        // }

        /* .index() of common use example. */

        // System.out.println(typingSentence.indexOf("z"));

        // System.out.println(typingSentence.toLowerCase().indexOf("t"));

        // System.out.println(typingSentence.substring(41));

        // System.out.println(typingSentence.substring(16, 19));

        /* .substring() of common use example. */
        
        String s = "Hello from the other side.";
        String sReversed = "";

        for(int i=0; i < s.length(); i++) {
            String ithLetter = s.substring(i,i+1);
            // add the letter at index i to what's already reversed.
            sReversed = ithLetter + sReversed;
        }

        System.out.println(s);
        System.out.println(sReversed);
    }
}
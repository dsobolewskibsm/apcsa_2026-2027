import java.util.Scanner;

public class BookParser
{
  public static void main(String[] args)
  {
    int wordCount = 0;
    
    BookLoader book = new BookLoader("drac_work.txt");
    String fullText = book.text;

    Scanner scan = new Scanner(System.in);

    String wordToSearchFor = "";

    System.out.println("This book parser will search the full text of the book Dracula and count the number of occurances of a string.");
    System.out.print("Please enter a string: ");
    wordToSearchFor = scan.nextLine();
    scan.close();

    for(int i = 0; i < (fullText.length()-wordToSearchFor.length()); i++)
    {
      String possibleSectionMatchString = fullText.substring(i, (i + wordToSearchFor.length()));

      // System.out.println(y.equals(z));
      if(possibleSectionMatchString.equalsIgnoreCase(wordToSearchFor)){
        wordCount++;
      }
    }

    System.out.println("How many times do they say the word \"" + wordToSearchFor + "\": " + wordCount);

  }
}
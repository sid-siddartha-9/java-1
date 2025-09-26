import java.util.*;
import java.util.Scanner;
import java.util.StringTokenizer;
public class shortOrLongWord 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter multiple lines of text (type 'END' to stop):");
        StringBuilder text = new StringBuilder();
        while(true)
        {
            String line = sc.nextLine();
            if(line.equalsIgnoreCase("END"))
            {
                break;
            }
            text.append(line).append(" ");
        }

        StringTokenizer tokeniser = new StringTokenizer(text.toString());
        String longestWord = "";
        String shortWord = "";

        while(tokeniser.hasMoreTokens())
        {
            String word = tokeniser.nextToken();
            if(word.length() > longestWord.length())
            {
                longestWord = word;
            }
            if ( shortWord.length() < word.length())
            {
                shortWord = word;
            }
        }

        System.out.println("shortest word : "+shortWord);
        System.out.println("longest word : "+longestWord);

    }
}

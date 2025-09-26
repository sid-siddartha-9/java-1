import java.util.*;

public class que_36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no.of line (Type end to stop ) : ");
        StringBuilder text = new StringBuilder();
        while(true)
        {
            String line = sc.next();
            if(line.equalsIgnoreCase("END"))
                break;
            text.append(line).append(" ");
        }
        StringTokenizer tokens = new StringTokenizer(text.toString());

        String largestWord = "";
        String SmallestWord = null;

        while(tokens.hasMoreTokens())
        {
            String word = tokens.nextToken();
            if(word.length() > largestWord.length())
                largestWord = word;
            
            if(SmallestWord == null || word.length() < SmallestWord.length())
                SmallestWord = word;
        }

        System.out.println("Largest word  : "+largestWord);
        System.out.println("Smallest word : "+SmallestWord);
    }
}

import java.util.*;
public class O6_bin_to_deci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter the no.of line and type end to stop : ");
        StringBuilder strBil = new StringBuilder();
        while(true)
        {
            String line = sc.next();
            if(line.equalsIgnoreCase("END"))
                break;
            strBil.append(line).append(" ");
        }
        StringTokenizer tokens = new StringTokenizer(strBil);
        String largestWord = "";
        String smallerWord = null;
        while(tokens.hasMoreTokens())
        {
            String word = tokens.nextTokens();
            if(word.length() > largestWord.length())
                largestWord = word;
            if(smallestWord == null || word.length() < smallestWord.length())
                smallestWord = word;
        }
        System.out.println("Largest word : "+largestWord);
        System.out.println("Smallest word : "+smallestWord);
    }
}


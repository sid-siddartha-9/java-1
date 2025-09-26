import java.util.*;
import java.util.Scanner;
public class que_32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Deque<Character> isPali = new ArrayDeque<>();
        System.out.println("Enter word : ");
        String word = sc.next();
        word = word.toLowerCase();
        for(int i = 0 ; i < word.length() ; i++)
        {
            isPali.add(word.charAt(i));
        }
        int flag = 1;
        while(isPali.size() > 1)
        {
            char first = isPali.removeFirst();
            char last = isPali.removeLast();
            if(first != last)
            {
                flag = 0;
                break;
            }
        }
        if(flag == 1)
            System.out.println("Pallindrome");
        else
            System.out.println("Not a pallindrome");

    }
}

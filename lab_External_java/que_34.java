import java.util.*;
import java.util.*;

public class que_34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String,String> countryCapitalMap = new HashMap<>();
        countryCapitalMap.put("India","New delhi");
        countryCapitalMap.put("USA", "Washington D.C.");
        countryCapitalMap.put("Japan", "Tokyo");
        countryCapitalMap.put("France", "Paris");
        countryCapitalMap.put("Germany", "Berlin");

        //key value pairs raavali antey ila cheyali
        System.out.println(countryCapitalMap);

        //key ichi capital kanukovali antey search
        System.out.println("Enter the country name to search its capital : ");
        String key = sc.next();
        if(countryCapitalMap.containsKey(key))
        {
            System.out.println("Capital of "+key+" : "+countryCapitalMap.get(key));
        } else {
            System.out.println("Not found");
        }

        //removing the key or deleting the key value pair
        System.out.println("Enter the country name to be deleted : ");
        String removeKey = sc.next();
        if(countryCapitalMap.containsKey(removeKey))
        {
            countryCapitalMap.remove(removeKey);
            System.out.println(removeKey+" has been removed");
            System.out.println(countryCapitalMap);
        }
        else{
            System.out.println("No element found.");
        }
    }
}

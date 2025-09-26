import java.util.*;
public class listIterations {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Grapes");

        Iterator<String> iterator = fruits.iterator();
        while(iterator.hasNext())
        {
            String fruit = iterator.next();
            System.out.println(fruit);
        }
        System.out.println("________________");
        ListIterator<String> listIterator = fruits.listIterator();
        while(listIterator.hasNext())
        {
            String fruit = listIterator.next();
            System.out.println(fruit);
        }
        System.out.println("________________");
        while(listIterator.hasPrevious())
        {
            String fruit = listIterator.previous();
            System.out.println(fruit);
        }
    }
}

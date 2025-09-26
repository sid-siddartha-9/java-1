import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class que_33 {
    public static List<Integer> removeDuplicates(List<Integer> nums)
    {
        HashSet<Integer> seen = new HashSet<>();
        List<Integer> uniquIntegers = new ArrayList<>();
        for(int i = 0 ; i < nums.size() ; i++)
        {
            int num = nums.get(i);
            if(!seen.contains(num))
            {
                seen.add(num);
                uniquIntegers.add(num);
            }
        }
        return uniquIntegers;
    }
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(3);
        nums.add(2);
        nums.add(5);
        nums.add(6);
        nums.add(7);
        nums.add(8);
        nums.add(5);

        List<Integer> result = removeDuplicates(nums);
        System.out.println(nums);
        System.out.println("List after removing duplicates: " + result);
    }
}

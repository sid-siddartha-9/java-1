import java.util.HashMap;
import java.util.TreeMap;

public class que_35 {
    public static void main(String[] args) {
        TreeMap<Integer,String> Student = new TreeMap<>();
        Student.put(20,"sid");
        Student.put(15,"jayanth");
        Student.put(27,"tulsi");
        Student.put(50,"lashya");
        Student.put(1,"abhay");
        Student.put(49,"rakesh");
        Student.put(24,"hima");
        Student.put(39,"patwary");
        Student.put(10,"koushik");
        Student.put(21,"sreenith");
        System.out.println("Student data Sorted by roll no : ");
        for(Integer rollNo : Student.keySet())
        {
            System.out.println("Roll no : "+rollNo+" Name : "+Student.get(rollNo));
        }
        System.out.println("******************************");
        System.out.println("Roll no : "+Student.firstKey()+" Name : "+Student.get(Student.firstKey()));
        System.out.println("Roll no : "+Student.lastKey()+" Name : "+Student.get(Student.lastKey()));
    }
}

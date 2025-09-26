import java.util.Scanner;
class Person 
{
    private int age;
    private String name;

    public Person(String name,int age)
    {
        this.name = name;
        this.age = age;
    }
    public int getAge()
    {
        return age;
    }
    public String getName()
    {
        return name;
    }
    public void set(int age,String name)
    {
        this.age = age;
        this.name = name;
    }
}
public class O11_personAgeName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Person p1 = new Person("sid",19);
        Person p2 = new Person("sindhu",18);
        System.out.println("I'm "+p1.getName()+" of "+p1.getAge()+" years old");
        System.out.println("she is "+p2.getName()+" of "+p2.getAge()+" years old");
        p1.set(17, "madhav");
        System.out.println("he is "+p1.getName()+" my brother of age "+p1.getAge());
    }
    
}

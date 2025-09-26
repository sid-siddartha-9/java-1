class Student 
{
    String name;
    int roll_no;
    Student(String name, int roll_no)
    {
        this.name = name;
        this.roll_no = roll_no;
    }
    void display()
    {
        System.out.println("Name : "+name);
        System.out.println("Roll no : "+roll_no);
    }

}
public class que_09 {
    public static void main(String args[])
    {
        Student s1 = new Student("siddartha",020);
        Student s2 = new Student("renu",19);
       
        s1.display();
        s2.display();
        
    }
}

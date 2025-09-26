public class O5_copy_constructor {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "siddartha";
        s1.roll_no = 9087;
        s1.password = "abcs";
        s1.marks[0] = 100;
        s1.marks[1] = 89;
        s1.marks[2] = 98;

        Student s2 = new Student(s1);
        s2.password = "xyz";

        System.out.println(s2.name);
        for (int i = 0; i < 3; i++) {
            System.out.println(s2.marks[i]);
        }
    }
    
}

class Student {
    int roll_no;
    String name;
    String password;
    int marks[];

    //copy constructor
    Student(Student s1){
        marks = new int[3];
        this.name = s1.name;
        this.roll_no = s1.roll_no;
        this.password = s1.password;
        this.marks = s1.marks;
        
    }

    Student(){
        marks = new int[3];
        System.out.println("Constructor called........");
    }
}
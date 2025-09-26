interface Person {
    void personalDetails();
}

interface Worker {
    void workDetails();
}

class employee implements Person,Worker
{
    private String name;
    private int age;
    private String designation;
    private double salary;

    employee(String name,int age,String designation,double salary)
    {
        this.name = name;
        this.age = age;
        this.designation = designation;
        this.salary = salary;
    }

    public void personalDetails()
    {
        System.out.println("Name : "+name);
        System.out.println("age : "+age);
    }

    public void workDetails()
    {
        System.out.println("Designation : "+designation);
        System.out.println("Salary : "+salary);
    }
}
public class que_18 {
    public static void main(String[] args) {
        employee sid = new employee("siddartha",19,"software developer",2500000);
        sid.personalDetails();
        System.out.println("-------------------------------------");
        sid.workDetails();
    }
}

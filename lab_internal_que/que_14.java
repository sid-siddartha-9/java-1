class Person
{
    protected String name;
    protected int age;

    public Person(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    void display()
    {
        System.out.println("Employee name : "+name);
        System.out.println("Age : "+age);
    }
}

class emp extends Person
{
    protected int empid;
    protected double salary;
    public emp(String name, int age, int empid, double salary)
    {
        super(name,age);
        this.empid = empid;
        this.salary = salary;
    }

    void display()
    {
        super.display();
        System.out.println("Id : "+empid);
        System.out.println("Salary : "+salary);
    }
}

class manager extends emp
{
    private String department;
    
    manager(String name, int age, int empid, double salary,String department)
    {
        super(name, age, empid, salary);
        this.department = department;
    }

    void display()
    {
        super.display();
        System.out.println("Department : "+department);
    }
}
public class que_14 {
    public static void main(String[] args) 
    {
        manager m = new manager("siddartha", 22, 7645, 2500000, "cse");
        m.display();   
    }
}

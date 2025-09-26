// User-defined exception class
class StudentDataException extends Exception {
    // Constructor that accepts a message
    public StudentDataException(String message) {
        super(message);
    }
}

// Student class
class Student {
    private String name;
    private int age;
    private double grade;

    // Constructor for Student
    public Student(String name, int age, double grade) throws StudentDataException {
        if (age <= 0) {
            throw new StudentDataException("Invalid age: Age must be positive.");
        }
        if (grade < 0 || grade > 100) {
            throw new StudentDataException("Invalid grade: Grade must be between 0 and 100.");
        }
        
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // Method to display student details
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
    }
}

// Main class to test the exception
public class Main {
    public static void main(String[] args) {
        try {
            // Creating a Student object with valid data
            Student student1 = new Student("Alice Johnson", 20, 85.5);
            student1.display();

            System.out.println("\n-------------------------\n");

            // Creating a Student object with invalid grade to trigger the exception
            Student student2 = new Student("Bob Smith", 18, 105);
            student2.display();

        } catch (StudentDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

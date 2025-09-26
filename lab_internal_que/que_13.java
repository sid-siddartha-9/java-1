// Superclass
class Emp {
    protected int empId;
    protected String empName;

    // Constructor for Emp class
    public Emp(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    // Method to display employee details
    public void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
    }
}

// Subclass for Part-time Employees
class PEmp extends Emp {
    private int hoursWorked;
    private double hourlyRate;

    // Constructor for PEmp class
    public PEmp(int empId, String empName, int hoursWorked, double hourlyRate) {
        super(empId, empName); // Call the superclass (Emp) constructor
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // Method to calculate part-time employee salary
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    // Override displayDetails method to include specific details
    @Override
    public void displayDetails() {
        super.displayDetails(); // Display common details
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: $" + hourlyRate);
        System.out.println("Part-time Salary: $" + calculateSalary());
    }
}

// Subclass for Full-time Employees
class FEmp extends Emp {
    private double monthlySalary;
    private double benefits;

    // Constructor for FEmp class
    public FEmp(int empId, String empName, double monthlySalary, double benefits) {
        super(empId, empName); // Call the superclass (Emp) constructor
        this.monthlySalary = monthlySalary;
        this.benefits = benefits;
    }

    // Method to calculate full-time employee total compensation
    public double calculateTotalCompensation() {
        return monthlySalary + benefits;
    }

    // Override displayDetails method to include specific details
    @Override
    public void displayDetails() {
        super.displayDetails(); // Display common details
        System.out.println("Monthly Salary: $" + monthlySalary);
        System.out.println("Benefits: $" + benefits);
        System.out.println("Total Compensation: $" + calculateTotalCompensation());
    }
}

// Main class to test the implementation
public class que_13 {
    public static void main(String[] args) {
        // Create a part-time employee
        PEmp partTimeEmp = new PEmp(101, "Alice Johnson", 20, 15.5);
        System.out.println("Part-time Employee Details:");
        partTimeEmp.displayDetails();

        System.out.println("\n-------------------------\n");

        // Create a full-time employee
        FEmp fullTimeEmp = new FEmp(102, "Bob Smith", 3000.0, 500.0);
        System.out.println("Full-time Employee Details:");
        fullTimeEmp.displayDetails();
    }
}

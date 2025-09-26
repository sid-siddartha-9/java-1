import java.util.Scanner;

class AgeException extends Exception {
    AgeException(String desc) {
        super(desc);
    }
}

public class UserDefinedException{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter age:");
            int age = sc.nextInt();
            if (age < 18) {
                throw new AgeException("Invalid age for Vaccination");
            }
            System.out.println("You are eligible for COVID vaccination");
            System.out.println("Vaccination Given");
        } catch (AgeException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            sc.close(); // It's a good practice to close the Scanner
        }
    }
}

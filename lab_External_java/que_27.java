import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class student implements Serializable
{
    int rollNo;
    String name;

    student(int rollNo, String name)
    {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display()
    {
        System.out.println("Name : "+name);
        System.out.println("Roll no : "+rollNo);
    }
}
public class que_27 {
    public static void main(String[] args) {
        // Steps to Serialize 
        // 1. Your object class should implement Serializable interface 
        // 2. add import java.io.Serializable; 
        // 3. FileOutputStream fileout new FileOutputStream(file path) 
        // 4. ObjectOutputStream out new ObjectOutputStream(fileOut); 
        // 5. out.writeObject(objectName) 
        // 6. out.close(); fileout.close();

        student stu = new student(20, "sid");
        // FileOutputStream fos = new FileOutputStream("serialize.ser");
        // ObjectOutputStream oos = new ObjectOutputStream(fos);
        // oos.writeObject(stu);

        try (FileOutputStream fos = new FileOutputStream("serialize.ser");
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            // Write the object to the file
            oos.writeObject(stu);
            System.out.println("Object has been serialized");

        } catch (IOException e) {
            System.err.println("An error occurred during serialization: " + e.getMessage());
        }

    }
}

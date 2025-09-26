import java.util.*;
import java.io.*;
public class que_26 {
    public static void main(String args[])
    {
        String sourceFile = "source.txt";
        String destinationFile = "destination.txt";
        try(FileInputStream r = new FileInputStream("source.txt");
         FileOutputStream w = new FileOutputStream("destination.txt"))
        {
                int data;
                while((data = r.read()) != -1)
                    w.write(data);
                System.out.println("File is successfully copied.");
        }catch(Exception e)
        {
            System.out.println("Something went wrong : "+e);
        }
            
    }
}

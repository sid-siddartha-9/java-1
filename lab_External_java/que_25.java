import java.util.*;
import java.io.*;
public class que_25
{
    public static void main(String args[])
    {
        
        Scanner sc = new Scanner(System.in);
        String sourceFile = "source.txt";
        File f = new File("source.txt");
        
        System.out.println("does file exists : "+f.exists());
        System.out.println("readable : "+f.canRead());
        System.out.println("Writeable : "+f.canWrite());
        System.out.println("File type : "+f.isDirectory());
        System.out.println("Is a file "+f.isFile());
        System.out.println("File length : "+f.length());
    }
}
import java.util.*;
import java.io.*;

public class que_28 {
    public static String getFileType(File file)
    {
        String fileName = file.getName();
        int lastIndex = fileName.lastIndexOf('.');
        if(lastIndex == -1 || lastIndex == fileName.length() - 1)
            return "unknown";
        return fileName.substring(lastIndex+1).toUpperCase();
    }
    public static void main(String[] args) {
        String fileName = "source.txt";
        File f = new File("source.txt");
        int lineCount = 0;
        int wordCount = 0;
        int charecterCount = 0;
        String fileType;
        fileType = getFileType(f);
        try(FileReader fr = new FileReader(f);
            BufferedReader br = new BufferedReader(fr))
        {
            //System.out.println("File type : "+f.getName());
            String line;
            while((line = br.readLine())!= null)
            {
                lineCount++;
                wordCount += line.trim().split("\\s").length;
                charecterCount += line.length();

            }
        } catch(Exception e)
        {
            System.out.println(e);
        }
        System.out.println("File type : "+fileType);
        System.out.println("Number of Characters: " + charecterCount);
        System.out.println("Number of Words: " + wordCount);
        System.out.println("Number of Lines: " + lineCount);
    }
}

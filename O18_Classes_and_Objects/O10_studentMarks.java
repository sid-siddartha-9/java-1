import java.util.Scanner;
class studentDetails
{
    int rollNo;
    String name;
    float score;
    String remarks;
    Scanner sc = new Scanner(System.in);
    public String assRem()
    {
        if(score >= 50)
            return "SELECTED";
        if(score < 50)
            return "NOT SELECTED";
        return "Invalid marks.";
    }

    public void enter()
    {
        System.out.print("Enter roll no : ");
        rollNo = sc.nextInt();
        System.out.print("Enter Student name : ");
        name = sc.nextLine();
        System.out.print("\nEnter score : ");
        score = sc.nextFloat();
    }

    public void display()
    {
        System.out.println("Name : "+name);
        System.out.println("rollNO : "+rollNo);
        System.out.println("Score : "+score);
        System.out.println("Remarks : "+assRem());
    }
}
public class O10_studentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentDetails st = new studentDetails();
        st.enter();
        st.display();

    }
}

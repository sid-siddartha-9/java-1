import java.util.Scanner;
public class O1_Print_n_to_1 {
    public static void prt(int n){
        if(n == 1)
        {
            System.out.print(n);
            return;
        }
        System.out.print(n+" ");
        prt(n-1);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        prt(n);
    }
}

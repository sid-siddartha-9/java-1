import java.util.Scanner;
public class O2_Print_1_to_n {
    public static void prt(int n){
        // System.out.print(n+" ");
        if(n == 0){
            return ;
        }
        prt(n-1);
        System.out.print(n+" ");
        return ;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        prt(n);
    }
}

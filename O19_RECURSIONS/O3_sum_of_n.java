import java.util.Scanner;

public class O3_sum_of_n {
    public static int sum(int n){
        // System.out.print(n+" ");
        int add = 0;
        if(n == 1 || n == 0){
            return n;
        }
        return n+sum(n-1);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int sum_of_dig = sum(n);
        System.out.println("Sum of digits till "+n+" : "+sum_of_dig);
    }
}

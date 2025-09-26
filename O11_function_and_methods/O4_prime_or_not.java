import java.util.Scanner;

public class O4_prime_or_not {
    public static void prime(int n){
        int a = 0;
        for(int i = 2;i <= Math.sqrt(n) ; i++){
            if(n%i == 0){
                a = 1;
                break;
            } 
        }
        if(a==0){
            System.out.print("Prime number.");
        } else {
            System.out.print("Not a prime number.");
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number  : ");
        int n = sc.nextInt();
        prime(n);
    }
}

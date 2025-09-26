import java.util.Scanner;
public class O5_all_primes_in_a_range {
    public static boolean prime_between_m_and_n(int n){
        int a = 0;
        for(int i = 2;i <= Math.sqrt(n) ; i++){
            if(n%i == 0){
                return false;
            } 
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number in the lowest range : ");
        int m = sc.nextInt();
        System.out.print("Enter the number in the highest range : ");
        int n = sc.nextInt();
        while(m<=n){
            if(prime_between_m_and_n(m)){
                System.out.print(m + " ");
            }
            m++;
        }
    }
    
}

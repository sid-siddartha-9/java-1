import java.util.Scanner;

public class O3_binomial_coeff {
    public static int fact(int n){
        int f = 1;
        for(int i = 1;i<=n;i++){
            f = f*i;
        }
        return f;
    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the upper coeff : ");
        int n = sc.nextInt();
        System.out.print("Enter the lower coeff : ");
        int r = sc.nextInt();
        double bino_coeff = fact(n)/(fact(r)*fact(n-r));
        System.out.print("Binomial coeffient : "+ bino_coeff);
    }
}

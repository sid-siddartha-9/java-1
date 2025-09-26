import java.util.Scanner;

public class O6_bin_to_deci {
    public static void binary(int n){
        int rem = 0;
        int sum = 0;
        int i = 0;
        int temp = n;
        if(n < 0){
            System.out.print("Entered number is invalid");
        } else {
            
            while(n!=0){
                rem = n%10;
                sum = sum + (rem*(int)(Math.pow(2,i)));
                n = n/10;
                i++;
            }
            System.out.print("Binary number of "+temp+"is : "+sum);

        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the binary number : ");
        int n = sc.nextInt();
        binary(n);
    }
}

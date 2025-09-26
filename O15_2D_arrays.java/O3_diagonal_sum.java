import java.util.Scanner;
public class O3_diagonal_sum {
    public static void main(String[] args) { //O(n^2)
        Scanner sc = new Scanner(System.in);
        int arr[][] = { {1,2,3,4},
                        {5,6,7,8},
                        {9,10,11,12},
                        {13,14,15,16}};
        //first O3_diagonal_sum
        int first_sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr[0].length; j++) {
                if(i==j){
                    first_sum = first_sum + arr[i][j];
                }

            }
        }
        int sec_sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if(i+j == 3){
                    sec_sum = sec_sum + arr[i][j];
                }

            }
        }
        System.out.println("sum : "+(first_sum+sec_sum));
    }
}

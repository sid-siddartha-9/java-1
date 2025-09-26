import java.util.Scanner;

public class O1_max_in_2d_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no.of rows : ");
        int r = sc.nextInt();
        System.out.print("Enter the no.of rows : ");
        int c = sc.nextInt();
        int arr[][] = new int[r][c];
        System.out.print("Enter the "+(r*c)+" elements into the matrix: ");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        int max = arr[0][0];
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if(arr[i][j] > max){
                    max = arr[i][j];
                }
            }
        }
        System.out.println("largest number in the given array : "+max);
        


    }
}

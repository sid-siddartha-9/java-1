import java.util.Scanner;
public class O2_spiral_matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][] = { {1,2,3,4},
                        {5,6,7,8},
                        {9,10,11,12},
                        {13,14,15,16}};
        int startrow = 0;
        int startcol = 0;
        int endrow = arr.length;
        int endcol = arr[0].length;
        
        //i = row and j = coloumn
        while(startrow <= endrow && startcol <=endcol){
            //top
        for (int i = startcol; i <= endcol; i++) {
            System.out.print(arr[startrow][i]+" ");
        }
        //right
        for (int i = startrow+1; i <= endrow; i++) {
                System.out.print(arr[i][endcol]+" ");
        }
        }
    }

}

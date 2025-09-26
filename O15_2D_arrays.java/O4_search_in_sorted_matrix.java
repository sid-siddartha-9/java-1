import java.util.Scanner;

public class O4_search_in_sorted_matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][] = { {10,20,30,40},
                        {15,25,35,45},
                        {27,29,37,48},
                        {32,33,39,50}};

    // int cell_val = arr[0][arr[0].length-1];
    int key;
    System.out.print("Enter the element to be searched : ");
    key = sc.nextInt();
    //top right starting point
    // int row = 0,col = arr[0].length - 1;
    // while (row<arr.length && col >= 0) {
    //     if(arr[row][col] == key){
    //         System.out.print("Found at("+row+","+col+")");
    //         break;
    //     }
    //     else if(key < arr[row][col]){
    //         col--;
    //     }
    //     else if(key > arr[row][col]){
    //         row++;
    //     }
    //  }


    //bottom left starting consider
    int row = arr.length-1,col = 0;
    while (row >= 0 && col < arr[0].length) {
        if(arr[row][col] == key){
            System.out.print("Found at("+row+","+col+")");
            break;
        }
        else if(key < arr[row][col]){
            row--;
        }
        else if(key > arr[row][col]){
            col++;
        }
     }
    


    }
}

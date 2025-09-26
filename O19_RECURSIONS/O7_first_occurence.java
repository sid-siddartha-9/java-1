import java.util.Scanner;

public class O7_first_occurence {
    public static int find(int arr[], int i,int key){
        if(i > arr.length-1){
            System.out.println("Entered key in not found in the given array");
            return 0;
        }
        if(arr[i] == key){
            System.out.println("found at index "+i);
            return 0;
        }
        return find(arr,i+1,key);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int arr[] = {1,2,7,4,5};
        System.out.print("Enter the key to be find out from the array : ");
        int key = sc.nextInt();
        find(arr, 0,key);
        
    }
}

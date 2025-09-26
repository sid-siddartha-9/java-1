import java.util.Scanner;
public class O1_pallindrome{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String name = sc.nextLine();
        int n = name.length();
        boolean ispallindrome = true;
        for(int i = 0;i < n/2;i++){
            if(name.charAt(i) != name.charAt(n-i-1)){
                ispallindrome = false;
            }
        } 
        if(ispallindrome == true){
            System.out.print("Entered string is a pallindrome");
        }
        else{
            System.out.print("Not a pallindrome");
        }
    }
}
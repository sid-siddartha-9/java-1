import java.util.Scanner;
import java.lang.Math;
public class O2_direction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name;
        System.out.print("Enter the string : ");
        name = sc.nextLine();
        int x = 0;
        int y = 0;
        for (int i = 0; i < name.length(); i++) {
            if(name.charAt(i)=='W'){
              x--;  
            } else if(name.charAt(i)=='E'){
                x++;
            } else if(name.charAt(i)=='N'){
                y++;
            } else if(name.charAt(i)=='S'){
                y--;
            }
        }
        System.out.println("final coordinate : ("+x+","+y+")");
        double a = Math.pow((0 - x), 2) + Math.pow((0 - y), 2);
        double displacement = Math.sqrt(a);
        System.out.print("displacement : "+displacement);

    }   
}

import java.util.Scanner;
import java.util.*;
import java.util.Random;
class supply 
{
    int foodCode;
    String foodName;
    String foodType;
    String sticker;
    Scanner sc = new Scanner(System.in);
    Random rand = new Random();

    public String getType()
    {
        if(foodType.equals("veg"))
            return "green";
        if(foodType.equals("non-veg"))
            return "red";
        if(foodType.equals("contains egg"))
            return "yellow";
        return "unknown";
    }

    public void foodln()
    {
        System.out.print("Enter the type of food : ");
        foodType = sc.nextLine().toLowerCase();
        System.out.print("Enter food name : ");
        foodName = sc.nextLine();
    }
    public void foodOut()
    {
        System.out.println("Food type : "+foodType);
        System.out.println("Food code : "+rand.nextInt(1000));
        System.out.println("Food name : "+foodName);
        System.out.println("sticker : "+getType());


    }
}
public class O9_foodSupply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        supply food = new supply();
        food.foodln();
        food.foodOut();
    }
}

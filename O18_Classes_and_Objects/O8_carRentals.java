import java.util.Scanner;
class carRentals
{
    int carId;
    String carType;
    float rent;
    public void getCar()
    {
        System.out.print("Enter car Id : ");
        Scanner sc = new Scanner(System.in);
        carId = sc.nextInt();
        System.out.print("Enter car Type : ");
        carType = sc.next();
    }
    public float getRent()
    {
        if(carType.equals("Small"))
           rent = 1000;
        if(carType.equals("Van"))
           rent = 800;
        if(carType.equals("SUV"))
            rent = 2500;
        return rent;
    }
    public void ShowCar(){
        System.out.println("Car Id : "+carId);
        System.out.println("Car Type : "+carType);
        System.out.println("Rent : "+getRent());
    }
}
public class O8_carRentals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        carRentals car = new carRentals();
        car.getCar();
        car.getRent();
        car.ShowCar();

        
    }
    
}

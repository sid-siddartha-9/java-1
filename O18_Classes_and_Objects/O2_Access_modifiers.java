

public class O2_Access_modifiers {
    public static void main(String[] args) {
        Pen p1 = new Pen(); //p1 is the pen object
        p1.setTip(6);
        System.out.print("Size of the pen tip p1 : "+p1.tip);
        p1.setColor("blue");
        System.out.print("\nColor of the pen p1 : "+p1.color);
        p1.setColor("Green");
        System.out.print("\nNew color of the pen p1 : "+p1.color);
        BankAccount b1 = new BankAccount();
        b1.userName = "Pulipalpula siddartha goud";
        System.out.print("\nUser name : "+b1.userName);
        b1.accNum = 90876;
        System.out.print("\nAccount no : "+b1.accNum);
        // b1.password = "siddartha";
        // System.out.println("password : ",b1.password); // password cannot be accessed as it is private
        b1.setPassword("SIDDARTHA");
    }
}

class BankAccount {
    String userName;
    int accNum;
    private String password;
    
    void setPassword(String pwd){
        password = pwd;
    }
}

class Pen {
    int tip;
    String color;

    void setTip(int newTip){
        tip = newTip;
    }

    void setColor(String newColor){
        color = newColor;
    }
}

class Student {
    String name;
    int age;
    float percentage;

    void calcPercentage(float phy, float math, float chem){
        percentage = (phy + math + chem)/3;
    }

}

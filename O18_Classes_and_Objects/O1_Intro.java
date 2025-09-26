public class O1_Intro {
    public static void main(String[] args) {
        Pen p1 = new Pen(); //p1 is the pen object
        p1.setTip(6);
        System.out.print("Size of the pen tip p1 : "+p1.tip);
        p1.setColor("blue");
        System.out.print("\nColor of the pen p1 : "+p1.color);
        p1.setColor("Green");
        System.out.print("\nNew color of the pen p1 : "+p1.color);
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
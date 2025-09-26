
public class O4_Intro_of_constructor {
    public static void main(String[] args) {
        Pen p1 = new Pen();
        p1.tip = 9;
        System.out.println(p1.tip);
    }
}

class Pen {
    int tip;
    String color;

    Pen(){
        System.out.println("Contructor is called.....");
    }
}
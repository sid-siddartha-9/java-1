

public class O3_Getters_and_setters {
    public static void main(String[] args) {
        Pen p1 = new Pen(); //p1 is the pen object
        p1.setTip(6);
        System.out.print("Size of the pen tip p1 : "+p1.getTip());
        p1.setColor("blue");
        System.out.print("\nColor of the pen p1 : "+p1.getColor());
        p1.setColor("Green");
        System.out.print("\nNew color of the pen p1 : "+p1.getColor());
    }
}

class Pen {
    private int tip;
    private String color;

    String getColor(){
        return this.color;
    }

    int getTip(){
        return this.tip;
    }

    void setTip(int newTip){
        this.tip = newTip;
    }

    void setColor(String newColor){
        this.color = newColor;
    }
}



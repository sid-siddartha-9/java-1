public class O6_inheritance {
    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();
    }
}

class Animal {
    String color;
    void eat(){
        System.out.println("Eat");
    }
    void breath(){
        System.out.println("Breath");
    }
}

class Fish extends Animal{
    int fins;
}
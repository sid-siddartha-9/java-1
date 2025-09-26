class Animal {
    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat meows");
    }
}

public class que_16 {
    public static void main(String[] args) {
        Animal myAnimal = new Dog();

        myAnimal = new Cat();
        myAnimal.sound();
    }
}


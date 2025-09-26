public class O12_abstraction 
{
    public static void main(String args[])
    {
        horse h = new horse();
        h.eat();
        h.walk();
    }
}

abstract class animal
{
    void eat()
    {
        System.out.println("Animal eats.");
    }

    abstract void walk();
}

class horse extends animal
{
    void walk()
    {
        System.out.println("Horse walks with four legs.");
    }
}

class hen extends animal
{
    void walk()
    {
        System.out.println("Hen walks with two legs.");
    }
}


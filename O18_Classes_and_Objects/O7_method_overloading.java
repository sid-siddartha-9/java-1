public class O7_method_overloading {
    public static void main(String[] args) {
        Calculator add = new Calculator();
        System.out.println("2 Float parameters : "+add.sum((float)2.4,(float)7.6));
        System.out.println("2 int parameters : "+add.sum(9,8));;
        System.out.println("3 int parameters : "+add.sum(2, 4, 8));
    }
}

class Calculator {
    int sum(int a, int b){
        return a+b;
    }
    float sum(float a,float b){
        return a + b;
    }
    int sum(int a,int b, int c){
        return a + b + c;
    }
}
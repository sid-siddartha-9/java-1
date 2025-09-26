// package O11_function_and_methods;

public class O1_add {
    // public static int add(){
    //     int a = 8;
    //     int b = 9;
    //     return a+b;
    // }
    public static int parameters_addition(int a,int b){
        int sum = a + b;
        return sum;
    }

    public static void main(String[] args) {
        // int addition = add();
        // System.out.print("addition : "+addition);
        // System.out.print(add());
        int addition = parameters_addition(2, 5);
        System.out.print("Addition : "+addition);
    }
}

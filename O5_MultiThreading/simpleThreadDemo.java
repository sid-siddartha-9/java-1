class SquareThread extends Thread
{
    private int[] numbers;
    public SquareThread(int[] numbers)
    {
        this.numbers = numbers;
    }
    public void run()
    {
        for(int num :  numbers)
        {
            System.out.println("square of "+num+" = "+(num*num));
        }
    }
}

class UpperCaseThread extends Thread
{
    private String text;
    public UpperCaseThread(String text)
    {
        this.text = text;
    }

    public void run()
    {
        System.out.println("Original Text : "+text);
        System.out.println("Upper case text : "+text.toUpperCase());
    }
}

public class simpleThreadDemo
{
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4};
        String text = "hello java";
        SquareThread sqArr = new SquareThread(numbers);
        UpperCaseThread uppCase = new UpperCaseThread(text);
        UpperCaseThread uppCase1 = new UpperCaseThread("siddu");

        
        sqArr.start();
        uppCase.start();
        uppCase1.start();
    }
}
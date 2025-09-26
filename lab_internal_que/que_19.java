interface Arr 
{
    void display();
}

interface Stack
{
    void push(int ele);
    void pop();
}

class stackArr implements Arr,Stack
{
    int st[];
    int n,top = -1;
    stackArr()
    {
        n = 5;
        st = new int[n];
    }

    public void push(int ele)
    {
        if(top == 4)
            System.out.println("stack overflow");
        else
        {
            st[++top] = ele;
        }
    }

    public void pop()
    {
        if(top == -1)
            System.out.println("stack underflow");
        else
        {
            top--;
        }
    }

    public void display()
    {
        System.out.println("Stack elements : ");
        for(int i = 0; i < top ; i++)
            System.out.print(st[i]+"  ");
    }

}
public class que_19 {
    
    public static void main(String args[])
    {
        stackArr s = new stackArr();
        s.push(5);
        s.push(6);
        s.push(7);
        s.push(8);
        s.push(9);
        s.display();
    }
}

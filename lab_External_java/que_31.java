import java.util.Stack;

public class que_31 {
    public static void sortStack(Stack<Integer> stack)
    {
        Stack<Integer> tempStack = new Stack<>();
        while(!stack.isEmpty())
        {
            int currElement = stack.pop();
            while(!tempStack.isEmpty() && tempStack.peek() > currElement)
                stack.push(tempStack.pop());
            tempStack.push(currElement);
        }

        while (!tempStack.isEmpty()) {
            stack.push(tempStack.pop());
        }
    }
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(4);
        stack.push(3);
        stack.push(6);
        stack.push(5);
        stack.push(1);
        stack.push(2);
        System.out.println(stack);
        sortStack(stack);
        System.out.println(stack);

    }
}

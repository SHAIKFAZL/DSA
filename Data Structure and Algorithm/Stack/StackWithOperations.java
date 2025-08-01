package Stack;

public class StackWithOperations {
    private int stackSize;
    private int[] data;
    private int top;
    public StackWithOperations(int size)
    {
        this.stackSize = size;
        data = new int[stackSize];
        top = -1;
    }
    public boolean isEmpty()
    {
        return top ==-1;
    }
    public boolean isOverFlow()
    {
        return top == stackSize-1;
    }
    public void push(int newData)
    {
        if(isOverFlow())
        {
            System.out.println("Stack is overflow");
            return;

        }
        data[++top] = newData;
    }
    public void pop(){
        if(isEmpty())
        {
            System.out.println("Stack is underflow");
            return;
        }
        System.out.println(data[top--]);
    }
    public int peek()
    {
        if(isEmpty())
        {
            return -1;
        }
        return data[top];

    }
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("No element in the stack");
            return;
        }
        int temp = top;
        while (temp>=0) {
            System.out.println(data[temp]);
            temp--;
        }
    }
    public static void main(String[] args) {
        StackWithOperations s =  new StackWithOperations(6);
        s.push(1);
        s.push(3);
        s.push(5);
        s.push(7);
        s.push(9);
        System.out.println(s.peek());
        s.display();

    }
    
}

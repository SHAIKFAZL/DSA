package Stack;

public class StackInterview {
    public class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data =  data;
            this.next = null;
        }
    }
    private Node top;
    private int size;
    public boolean isEmpty()
    {
        return top == null;
    }
    public void push(int data)
    {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
    }
    public int pop()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return -1;
        }
        int poped = top.data;
        top = top.next;
        size--;
        return poped;
    }
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Stack is Empty");
            return;
        }
        Node temp = top;
        while (temp!=null) {
            System.out.println(temp.data);
            temp = temp.next;
            
        }
    }
        public void InsertAtPostion(int data,int pos)
        {
            if(pos<0 || pos>size)
            {
                System.out.println("Invalid position");
                return;
            }
            insert(data, pos);


        }
        public void insert(int data,int pos)
        {
            if(pos==0)
            {
                push(data);
                return;
            }
            int temp = pop();
            insert(data,pos-1);
            push(temp);
        }
        public void insertAtbottom(int data)
        {
            if(isEmpty())
            {
                push(data);
            }
            else{
                int temp = pop();
                insertAtbottom(data);
                push(temp);
            }
        }
        public void reverse()
        {
            if(!isEmpty())
            {
                int temp = pop();
                reverse();
                insertAtbottom(temp);
            }
        }
    public static void main(String[] args) {
        StackInterview s = new StackInterview();
        s.push(10);
        s.push(11);
        s.push(13);
        s.InsertAtPostion(12, 1);
        s.display();
        System.out.println("reverse the stack ");
        s.reverse();
        s.display();

    }
}


package Stack;
public class StackWithLinkedList {
   public  class Node{
           int data;
           Node next;
           Node(int data)
           {
            this.data = data;
            this.next = null;
           }
           
        }
           private Node top;
           public StackWithLinkedList()
           {
                   top  = null;
           }
           public boolean isEmpty()
           {
            return top == null;
           }
           public void push(int data)
           {
            Node newNode = new Node(data);
            newNode.next = top;
            top = newNode;
           }
           public void pop()
           {
            if(isEmpty())
            {
                System.out.println("Stack is Empty");
                return;
            }
            top = top.next;
        }
        public int peek()
        {
            if(isEmpty())
            {
                System.out.println("Stack is Empty");
                return -1;
            }
            return top.data;

        }
        public void display()
        {
            if(isEmpty())
            {
                System.out.println("Stack is Empty");
                return;
            }
            Node temp = top;
            while(temp!=null)
            {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
        public static void main(String[] args) {
            StackWithLinkedList s = new StackWithLinkedList();
            s.push(10);
            s.push(11);
            s.display();
            s.pop();
            s.display();
            s.peek();
        }
    }
    

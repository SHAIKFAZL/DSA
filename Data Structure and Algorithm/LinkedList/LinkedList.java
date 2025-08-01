public class LinkedList {
    Node head;
    class Node{
        String data;
        Node next;
        Node(String data)
        {
            this.data= data;
            this.next = null;
        }
    }
    public boolean isEmpty()
    {
        return head == null;
    }
    public void addInsert(String data)
    {
        Node newNode = new Node(data);
        if(head == null)
        {
            head = newNode;
        }
        
    }
    public static void main(String[] args) {
        
    }
    
}

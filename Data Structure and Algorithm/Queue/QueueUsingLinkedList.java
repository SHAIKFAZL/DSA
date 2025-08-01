package Queue;
public class QueueUsingLinkedList {
    public class Node {
    int data;
    Node next;
    Node(int data)
    {
        this.data = data;
        this.next = null;
    }
}
   Node rear, front;
   QueueUsingLinkedList()
   {
    this.rear = this.front = null;
   }
   public void isEmpty()
   {
    if(rear == null)
    {}
   }
}

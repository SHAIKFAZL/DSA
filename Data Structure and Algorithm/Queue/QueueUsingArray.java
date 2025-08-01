package Queue;

public class QueueUsingArray {
    int[] queue;
    int size,rear;
    QueueUsingArray(int n)
    {
        this.size = n;
        queue = new int[size];
        rear = -1;
    }
    public boolean isEmpty()
    {
        return rear ==-1;
    }
    public void enque(int data)
    {
        if(rear == size-1)
        {
            System.out.println("Queue is Full");
            return;
        }
        
        queue[++rear] = data;
    }
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("No data");
            return -1;
        }
        int front = queue[0];
        for(int i = 0;i<rear;i++)
        {
            queue[i] = queue[i+1];
        }
        rear--;
        return front;
    }
    public int peek()
    {
        return queue[0];
    }
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("No data");
            return;
        }
        for(int i = 0;i<=rear;i++)
        {
            System.out.println(queue[i]+" ");
        }
    }

    public static void main(String[] args) {
        QueueUsingArray q = new QueueUsingArray(4);
        q.enque(10);
        q.enque(20);
        q.enque(30);
        q.enque(40);
        q.display();
        System.out.println("Now peek and dequeue elements :");
        while(!q.isEmpty())
        {
            System.out.println(q.peek());
            q.dequeue();
        }
        q.display();

    
    }
}

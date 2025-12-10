public class MyQueue
{
    private Node front;
    private Node rear;
    private int size;

    //O(1)
    public MyQueue()
    {
        front = null;
        rear = null;
        size = 0;
    }

    //O(1)
    public void enqueue(Car car)
    {
        Node newNode = new Node(car);

        if(isEmpty())
        {
            front = newNode;
            rear = newNode;
        }
        else
        {
            rear.setNext(newNode);
            rear = newNode;
        }
        size++;
    }

    //O(1)
    public Car dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty!");
            return null;
        }

        Car car = front.getData();
        front = front.getNext();

        if(front == null){rear = null;}

        size--;
        return car;
    }

    //O(1)
    public Car peekFront()
    {
        if(isEmpty()){return null;}
        return front.getData();
    }

    public boolean isEmpty(){return front == null;}  //O(1)

    public int getSize(){return size;}  //O(1)

    public Node getFront(){return front;}  //O(1)

    /**
     * Check if a car ID exists in queue
     * O(n)
     */
    public boolean containsCarId(String carId)
    {
        Node current = front;
        while (current != null)
        {
            if(current.getData().getCarId().equals(carId)){return true;}
            current = current.getNext();
        }
        return false;
    }

    //O(n)
    public void display()
    {
        Node current = front;
        System.out.print("Queue : [");
        while (current != null)
        {
            System.out.print(current.getData());
            if (current.getNext() != null){System.out.print(" ← ");}
            current = current.getNext();
        }
        System.out.println("]");
    }
}
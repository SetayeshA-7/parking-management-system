public class LinkedListStack
{
    private Node top;
    private int size;
    private int capacity;

    //O(1)
    public LinkedListStack(int capacity)
    {
        this.capacity = capacity;
        this.size = 0;
        this.top = null;
    }

    //O(1)
    public boolean push(Car car)
    {
        if (isFull())
        {
            System.out.println("Stack is full!");
            return false;
        }

        Node newNode = new Node(car);
        newNode.setNext(top);
        top = newNode;
        size++;
        return true;
    }

    //O(1)
    public Car pop()
    {
        if (isEmpty())
        {
            System.out.println("Stack is empty!");
            return null;
        }

        Car car = top.getData();
        top = top.getNext();
        size--;
        return car;
    }

    //O(1)
    public Car peek()
    {
        if(isEmpty()){return null;}
        return top.getData();
    }

    public boolean isEmpty(){return top == null;}  //O(1)

    public boolean isFull(){return size >= capacity;}  //O(1)

    public int getSize(){return size;}  //O(1)

    public int getCapacity(){return capacity;}  //O(1)

    public Node getTop(){return top;}  //O(1)

    //O(n)
    public void display()
    {
        Node current = top;
        System.out.print("| ");
        while (current != null)
        {
            System.out.print(current.getData() + " | ");
            current = current.getNext();
        }
        System.out.println();
    }
}
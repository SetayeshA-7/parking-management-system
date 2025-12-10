public class Node
{
    private Car data;
    private Node next;

    //O(1)
    public Node(Car data)
    {
        this.data = data;
        this.next = null;
    }

    public Car getData(){return data;}  //O(1)

    public Node getNext(){return next;}  //O(1)

    public void setNext(Node next){this.next = next;}  //O(1)
}
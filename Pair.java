public class Pair
{
    private int first;
    private int second;

    //O(1)
    public Pair(int first, int second)
    {
        this.first = first;
        this.second = second;
    }

    public int getFirst(){return first;}  //O(1)

    public int getSecond(){return second;}  //O(1)

    public void setFirst(int first){this.first = first;}  //O(1)

    public void setSecond(int second){this.second = second;}  //O(1)

    //O(1)
    @Override
    public String toString(){return "(" + first + ", " + second + ")";}
}
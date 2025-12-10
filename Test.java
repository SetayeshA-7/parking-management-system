//تست اولیه پشته

public class Test
{
    public static void main(String[] args)
    {
        System.out.println("=== Test ===");

        LinkedListStack stack = new LinkedListStack(3);

        System.out.println("Empty? " + stack.isEmpty());
        System.out.println("Full? " + stack.isFull());

        Car car1 = new Car("12B123");
        Car car2 = new Car("34D456");

        stack.push(car1);
        stack.push(car2);

        System.out.println("Stack size: " + stack.getSize());
        stack.display();

        Car popped = stack.pop();
        System.out.println("It went out: " + popped);
        stack.display();

        System.out.println("Successful Test :)");
    }
}

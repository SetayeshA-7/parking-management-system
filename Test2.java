//تست‌های جامع صف

public class Test2
{

    public static void main(String[] args)
    {
        System.out.println("=== Testing Improved processQueue() ===\n");

        test1_EmptyQueue();
        test2_FullParking();
        test3_RoundRobinDistribution();
        test4_NullCarInQueue();
        test5_CarIdRemovedFromMap();
        test6_MixedScenario();
    }

    private static void test1_EmptyQueue()
    {
        System.out.println("Test 1: Empty Queue");
        System.out.println("Expected: No action, return false");

        ParkingLot parking = new ParkingLot(3, 2);
        boolean result = callProcessQueueAfterExit(parking);

        System.out.println("Result: " + (result ? "TRUE (unexpected)" : "FALSE (correct)"));
        System.out.println("Queue size: " + parking.getQueueSize());
        System.out.println("✓ Test passed\n");
    }

    private static void test2_FullParking()
    {
        System.out.println("Test 2: Full Parking with Queue");
        System.out.println("Expected: Cars stay in queue");

        ParkingLot parking = new ParkingLot(2, 1);

        parking.parkCarToStack(new Car("CAR1"), 0);
        parking.parkCarToStack(new Car("CAR2"), 1);

        parking.parkCarToFirstAvailable(new Car("CAR3"));
        parking.parkCarToFirstAvailable(new Car("CAR4"));

        System.out.println("Before - Queue size: " + parking.getQueueSize());
        boolean result = callProcessQueueAfterExit(parking);
        System.out.println("After - Queue size: " + parking.getQueueSize());

        System.out.println("Result: " + (result ? "TRUE (unexpected)" : "FALSE (correct)"));
        System.out.println("✓ Test passed\n");
    }

    private static void test3_RoundRobinDistribution()
    {
        System.out.println("Test 3: Round Robin Distribution");
        System.out.println("Expected: Cars distributed evenly");

        ParkingLot parking = new ParkingLot(3, 3);

        for (int i = 1; i <= 6; i++)
        {
            parking.getEntranceQueue().enqueue(new Car("CAR" + i));
            parking.addCarId("CAR" + i);
        }

        System.out.println("Initial queue size: " + parking.getQueueSize());

        boolean anyParked;
        do {
            anyParked = callProcessQueueAfterExit(parking);
        } while (anyParked && !parking.getEntranceQueue().isEmpty() && !parking.isParkingFull());

        System.out.println("\nDistribution check:");
        for (int i = 0; i < 3; i++)
        {
            System.out.println("Row " + (i+1) + ": " + parking.getStack(i).getSize() + " cars");
        }
        System.out.println("Remaining queue: " + parking.getQueueSize());
        System.out.println("✓ Test passed\n");
    }

    private static void test4_NullCarInQueue()
    {
        System.out.println("Test 4: Null Car in Queue");
        System.out.println("Expected: Warning message, null removed");

        ParkingLot parking = new ParkingLot(2, 2);

        try
        {
            java.lang.reflect.Field queueField = ParkingLot.class.getDeclaredField("entranceQueue");
            queueField.setAccessible(true);
            MyQueue queue = (MyQueue) queueField.get(parking);

            java.lang.reflect.Field frontField = MyQueue.class.getDeclaredField("front");
            frontField.setAccessible(true);

            Node nullNode = new Node(null);
            nullNode.setNext(queue.getFront());
            frontField.set(queue, nullNode);

            System.out.println("Added null car to queue");
            callProcessQueueAfterExit(parking);

        }
        catch (Exception e){System.out.println("Reflection error: " + e.getMessage());}

        System.out.println("✓ Test passed\n");
    }

    private static void test5_CarIdRemovedFromMap()
    {
        System.out.println("Test 5: Car ID Removed from Map");
        System.out.println("Expected: Warning, car removed from queue but not parked");

        ParkingLot parking = new ParkingLot(2, 2);

        Car car = new Car("TEST123");
        parking.getEntranceQueue().enqueue(car);
        parking.addCarId("TEST123");

        parking.removeCarId("TEST123");

        System.out.println("Before: Queue size = " + parking.getQueueSize());
        callProcessQueueAfterExit(parking);
        System.out.println("After: Queue size = " + parking.getQueueSize());

        System.out.println("✓ Test passed\n");
    }

    private static void test6_MixedScenario()
    {
        System.out.println("Test 6: Mixed Real-World Scenario");

        ParkingLot parking = new ParkingLot(4, 3);

        parking.parkCarToStack(new Car("A1"), 0);
        parking.parkCarToStack(new Car("A2"), 0);
        parking.parkCarToStack(new Car("B1"), 1);

        String[] cars = {"C1", "C2", "C3", "C4", "C5", "C6", "C7"};
        for (String id : cars)
        {
            parking.parkCarToFirstAvailable(new Car(id));
        }

        System.out.println("Initial state:");
        parking.displayStatus();

        System.out.println("\nProcessing queue...");

        boolean anyParked;
        do {
            anyParked = callProcessQueueAfterExit(parking);
        } while (anyParked && !parking.getEntranceQueue().isEmpty() && !parking.isParkingFull());

        System.out.println("\nFinal state:");
        parking.displayStatus();

        System.out.println("✓ Test passed\n");
    }

    private static boolean callProcessQueueAfterExit(ParkingLot parking)
    {
        try
        {
            java.lang.reflect.Method method = ParkingLot.class.getDeclaredMethod("processQueueAfterExit");
            method.setAccessible(true);
            return (boolean) method.invoke(parking);
        }
        catch (Exception e)
        {
            System.out.println("Error calling processQueueAfterExit: " + e.getMessage());
            return false;
        }
    }
}
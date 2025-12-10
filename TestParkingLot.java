//تست کامل پارکینگ

public class TestParkingLot
{
    public static void main(String[] args)
    {
        System.out.println("=== Full ParkingLot Test ===");

        // 1. Create parking
        System.out.println("\n1. Creating 3x2 parking:");
        ParkingLot parking = new ParkingLot(3, 2);

        // 2. Show initial status
        parking.displayStatus();

        // 3. Park cars
        System.out.println("\n2. Parking cars:");
        parking.parkCarToFirstAvailable(new Car("12B123"));
        parking.parkCarToFirstAvailable(new Car("34D456"));
        parking.parkCarToFirstAvailable(new Car("78G789"));

        parking.displayStatus();

        // 4. Park in specific row
        System.out.println("\n3. Park in row 2:");
        parking.parkCarToStack(new Car("90S012"), 1); // Row 2

        // 5. Search for cars
        System.out.println("\n4. Searching for cars:");
        Pair result1 = parking.findCar("34D456");
        System.out.println("   Position of 34D456: Row " + (result1.getFirst() + 1) + ", Position " + (result1.getSecond() + 1));

        Pair result2 = parking.findCar("999");
        if (result2.getFirst() == -1){System.out.println("Car 999 not found (correct)");}

        // 6. Exit cars
        System.out.println("\n5. Exiting cars:");
        boolean exit1 = parking.removeCarFromStackFront("90S012"); // Should succeed
        System.out.println("   Exit 90S012: " + (exit1 ? "SUCCESS" : "FAILED"));

        boolean exit2 = parking.removeCarFromStackFront("34D456"); // Should fail (not at front)
        System.out.println("   Exit 34D456: " + (exit2 ? "SUCCESS (unexpected)" : "FAILED (expected)"));

        parking.displayStatus();

        // 7. Full capacity test
        System.out.println("\n6. Full capacity test:");
        parking.parkCarToFirstAvailable(new Car("11B111"));
        parking.parkCarToFirstAvailable(new Car("22D222"));
        parking.parkCarToFirstAvailable(new Car("33G333")); // This might stay in queue

        parking.displayStatus();

        // 8. Test Merge Sort
        System.out.println("\n7. Testing Merge Sort:");
        System.out.println("Before sorting row 1:");
        displayStack(parking.getStack(0));

        parking.sortStack(0); // Sort row 1

        System.out.println("After sorting row 1:");
        displayStack(parking.getStack(0));

        // Display final status
        parking.displayStatus();

        // 9. Test moveBetweenStacks
        System.out.println("\n8. Testing moveBetweenStacks:");

        // First, let's create a new parking lot for clean test
        System.out.println("\n--- Creating new parking lot for move test ---");
        ParkingLot parking2 = new ParkingLot(4, 3); // 4 rows, capacity 3 each

        // Add some cars to specific rows
        parking2.parkCarToStack(new Car("CAR1"), 0);
        parking2.parkCarToStack(new Car("CAR2"), 0);
        parking2.parkCarToStack(new Car("CAR3"), 0); // Row 0 full

        parking2.parkCarToStack(new Car("CAR4"), 1);
        parking2.parkCarToStack(new Car("CAR5"), 1); // Row 1 has 2 cars

        parking2.parkCarToStack(new Car("CAR6"), 2); // Row 2 has 1 car
        // Row 3 is empty

        parking2.displayStatus();

        // Test 1: Move from row 0 to row 3 (row 3 has space)
        System.out.println("\n--- Test 1: Move from row 1 to row 3 (target has space) ---");
        parking2.moveBetweenStacks(0, 3);
        parking2.displayStatus();

        // Test 2: Move to full row (should use adjacent rows)
        System.out.println("\n--- Test 2: Move from row 1 to row 0 (target is full) ---");
        parking2.parkCarToStack(new Car("CAR7"), 3); // Fill row 3 a bit
        parking2.parkCarToStack(new Car("CAR8"), 3);
        parking2.displayStatus();

        parking2.moveBetweenStacks(1, 3); // Try to move to almost-full row
        parking2.displayStatus();

        // 10. Additional Merge Sort test with unsorted data
        System.out.println("\n--- Additional Merge Sort Test ---");
        ParkingLot parking3 = new ParkingLot(2, 4);

        // Add cars in random order
        parking3.parkCarToStack(new Car("Z999"), 0);
        parking3.parkCarToStack(new Car("A111"), 0);
        parking3.parkCarToStack(new Car("M555"), 0);
        parking3.parkCarToStack(new Car("B222"), 0);

        System.out.println("Before sorting:");
        displayStack(parking3.getStack(0));

        parking3.sortStack(0);

        System.out.println("After sorting:");
        displayStack(parking3.getStack(0));

        System.out.println("\n=== All tests completed successfully! ===");
    }

    // Helper method to display stack content
    private static void displayStack(LinkedListStack stack) {
        if (stack == null)
        {
            System.out.println("Stack is null");
            return;
        }

        Node current = stack.getTop();
        System.out.print("   Stack [" + stack.getSize() + "/" + stack.getCapacity() + "]: ");

        if (current == null)
        {
            System.out.println("EMPTY");
            return;
        }

        while (current != null)
        {
            System.out.print(current.getData() + " ");
            current = current.getNext();
        }
        System.out.println();
    }
}
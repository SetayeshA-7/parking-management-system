// تست‌های ثابت سیستم

public class TestFixed
{
    public static void main(String[] args)
    {
        System.out.println("=== Testing Fixed Parking System ===");

        // 1. Create parking
        ParkingLot parking = new ParkingLot(3, 2);

        // 2. Test queue behavior
        System.out.println("\n1. Testing queue behavior:");
        System.out.println("Adding 5 cars when parking has 6 total capacity:");

        parking.parkCarToFirstAvailable(new Car("CAR1"));
        parking.parkCarToFirstAvailable(new Car("CAR2"));
        parking.parkCarToFirstAvailable(new Car("CAR3"));
        parking.parkCarToFirstAvailable(new Car("CAR4"));
        parking.parkCarToFirstAvailable(new Car("CAR5"));

        parking.displayStatus();

        // 3. Test moveBetweenStacks exactly as file says
        System.out.println("\n2. Testing moveBetweenStacks:");
        System.out.println("Filling row 1 completely:");

        // Emptying the parking lot
        parking = new ParkingLot(4, 3); // 4 rows, 3 capacity

        // Filling in row 0
        parking.parkCarToStack(new Car("A1"), 0);
        parking.parkCarToStack(new Car("A2"), 0);
        parking.parkCarToStack(new Car("A3"), 0);

        // Add to row 1
        parking.parkCarToStack(new Car("B1"), 1);
        parking.parkCarToStack(new Car("B2"), 1);

        // Row2, Row3 empty
        parking.displayStatus();

        System.out.println("\nMoving from row 1 to row 3:");
        parking.moveBetweenStacks(1, 3);
        parking.displayStatus();

        System.out.println("\nMoving from row 0 to row 3 (target row 3 is full):");
        parking.moveBetweenStacks(0, 3);
        parking.displayStatus();

        // 4. CORRECTED: Test removing from front only
        System.out.println("\n3. Testing remove from front only:");

        // First show current status
        System.out.println("Current parking status:");
        parking.displayStatus();

        // A3 should be in row 4 (top of stack)
        System.out.println("\nTrying to remove A3 (should be at front of row 4):");
        boolean result1 = parking.removeCarFromStackFront("A3");
        System.out.println("Result: " + (result1 ? "SUCCESS ✓" : "FAILED ✗"));

        // A2 should be in row 1 (top of stack)
        System.out.println("\nTrying to remove A2 (should be at front of row 1):");
        boolean result2 = parking.removeCarFromStackFront("A2");
        System.out.println("Result: " + (result2 ? "SUCCESS ✓" : "FAILED ✗"));

        // 5. Test truly inaccessible car
        System.out.println("\n4. Testing truly inaccessible car:");

        ParkingLot parking2 = new ParkingLot(1, 3); // One row with capacity 3
        parking2.parkCarToStack(new Car("CAR1"), 0);
        parking2.parkCarToStack(new Car("CAR2"), 0);
        parking2.parkCarToStack(new Car("CAR3"), 0);

        System.out.println("Created stack: CAR3 → CAR2 → CAR1 (top to bottom)");

        // CAR2 is in the middle, should not be removable
        System.out.println("\nTrying to remove CAR2 (not at front, should fail):");
        boolean result3 = parking2.removeCarFromStackFront("CAR2");
        System.out.println("Result: " + (result3 ? "SUCCESS ✗ (BUG!)" : "FAILED ✓ (correct)"));

        // CAR3 is at top, should be removable
        System.out.println("\nTrying to remove CAR3 (at front, should succeed):");
        boolean result4 = parking2.removeCarFromStackFront("CAR3");
        System.out.println("Result: " + (result4 ? "SUCCESS ✓" : "FAILED ✗"));

        // After removing CAR3, CAR2 becomes top
        System.out.println("\nAfter removing CAR3, CAR2 should now be at front");
        System.out.println("Trying to remove CAR2 (now should succeed):");
        boolean result5 = parking2.removeCarFromStackFront("CAR2");
        System.out.println("Result: " + (result5 ? "SUCCESS ✓" : "FAILED ✗"));

        System.out.println("\n=== All tests completed ===");
    }
}
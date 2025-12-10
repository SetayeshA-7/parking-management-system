//تست خروج از جلوی پشته

public class Test1
{
    public static void main(String[] args)
    {
        System.out.println("=== FINAL TEST - Removing from front only ===");

        ParkingLot parking = new ParkingLot(3, 3);

        // Filling in row1
        parking.parkCarToStack(new Car("CAR1"), 0);
        parking.parkCarToStack(new Car("CAR2"), 0);
        parking.parkCarToStack(new Car("CAR3"), 0);

        System.out.println("\nInitial state - Row 1:");
        parking.getStack(0).display();

        // Test 1 : First car exit (CAR3)
        System.out.println("\nTest 1: Remove CAR3 (should succeed):");
        boolean result1 = parking.removeCarFromStackFront("CAR3");
        System.out.println("Result: " + (result1 ? "SUCCESS" : "FAILED"));
        parking.getStack(0).display();

        // Test 2 : Exiting a car that is not the first (CAR1)
        System.out.println("\nTest 2: Remove CAR1 (should fail - not at front):");
        boolean result2 = parking.removeCarFromStackFront("CAR1");
        System.out.println("Result: " + (result2 ? "SUCCESS - ERROR!" : "FAILED - CORRECT!"));
        parking.getStack(0).display();

        // Test 3 : First new car exit (CAR2)
        System.out.println("\nTest 3: Remove CAR2 (now at front, should succeed):");
        boolean result3 = parking.removeCarFromStackFront("CAR2");
        System.out.println("Result: " + (result3 ? "SUCCESS" : "FAILED"));
        parking.getStack(0).display();

        // Test 4 : Now CAR1 is first
        System.out.println("\nTest 4: Remove CAR1 (now at front, should succeed):");
        boolean result4 = parking.removeCarFromStackFront("CAR1");
        System.out.println("Result: " + (result4 ? "SUCCESS" : "FAILED"));
        parking.getStack(0).display();

        System.out.println("\n=== Test Complete ===");
    }
}
import java.util.HashMap;

/**
 * n = تعداد ردیف‌های پارکینگ
 * m = تعداد خودروها در یک ردیف (ظرفیت)
 * q = تعداد خودروها در صف انتظار
 */

public class ParkingLot
{
    private MyQueue entranceQueue;
    private LinkedListStack[] parkingStacks;
    private int numStacks;
    private int stackCapacity;
    private HashMap<String, Boolean> carIds;

    //O(n)
    public ParkingLot(int numStacks, int stackCapacity)
    {
        this.numStacks = numStacks;
        this.stackCapacity = stackCapacity;
        this.entranceQueue = new MyQueue();
        this.parkingStacks = new LinkedListStack[numStacks];
        this.carIds = new HashMap<>();
        //O(n)
        for (int i = 0; i < numStacks; i++){parkingStacks[i] = new LinkedListStack(stackCapacity);}
        System.out.println("Parking lot created with " + numStacks + " rows (each: " + stackCapacity + " cars)");
    }

    //Checking if the car ID already exists in the parking lot or queue
    //O(1)
    private boolean carIdExists(String carId){return carIds.containsKey(carId);}

    //Add and Remove a car ID to the map
    protected void addCarId(String carId){carIds.put(carId, true);}  //O(1)
    protected void removeCarId(String carId){carIds.remove(carId);}  //O(1)

    //Check all stacks for a car ID
    //O(n*m)
    private boolean checkAllStacksForCarId(String carId)
    {
        for (LinkedListStack stack : parkingStacks)  //O(n)
        {
            Node current = stack.getTop();
            while (current != null)  //O(m)
            {
                if (current.getData().getCarId().equals(carId)){return true;}
                current = current.getNext();
            }
        }
        return false;
    }

    //Check queue for a car ID
    //O(q)
    private boolean checkQueueForCarId(String carId)
    {
        Node current = entranceQueue.getFront();
        while (current != null)  //O(q)
        {
            if (current.getData().getCarId().equals(carId)){return true;}
            current = current.getNext();
        }
        return false;
    }

    //==== 1. Parking Operations ====

    /**
     * Park car in first available space
     * Car is added to queue, then processed if space available
     * O(n)
     */

    public String parkCarToFirstAvailable(Car car)
    {
        if (car == null){return "Cannot park null car!";}  //O(1)

        String carId = car.getCarId();

        // Checking if the car ID already exists
        if (carIdExists(carId))  //O(1)
        {
            return "Car ID " + carId + " already exists in parking or queue!";
        }

        if (isParkingFull())  //O(n)
        {
            return "Parking is full! Car " + car + " cannot enter.";
        }

        // 1. Add car to entrance queue
        entranceQueue.enqueue(car);  //O(1)
        // 2. Add car ID to map
        addCarId(carId);  //O(1)
        System.out.println("Car " + car + " added to queue");

        boolean parked = processOneCarFromQueue();  //O(n)
        if (parked)  //O(1)
        {
            String message = "Car " + carId + " parked successfully";
            System.out.println("✓ " + message);
            return message;
        }
        else  //O(1)
        {
            String message = "Could not park car " + carId;
            System.out.println("! " + message);
            return message;
        }
    }

    /**
     * Park car in specific row
     * Car is added to queue, then parked in specific row if space available
     * O(1)
     */
    public boolean parkCarToStack(Car car, int stackNum)
    {
        if (car == null)  //O(1)
        {
            System.out.println("Cannot park null car!");
            return false;
        }

        String carId = car.getCarId();  //O(1)

        // Checking if the car ID already exists
        if (carIdExists(carId))  //O(1)
        {
            System.out.println("Car ID " + carId + " already exists in parking or queue!");
            return false;
        }

        if (stackNum < 0 || stackNum >= numStacks)  //O(1)
        {
            System.out.println("Invalid row number: " + (stackNum+1));
            return false;
        }

        //Check if the specific row has space
        if (parkingStacks[stackNum].isFull())  //O(1)
        {
            System.out.println("Row " + (stackNum+1) + " is full, car remains in queue");
            return false;
        }

        // 1. Add car to queue
        entranceQueue.enqueue(car);  //O(1)
        // 2. Add car ID to map
        addCarId(carId);  //O(1)
        System.out.println("Car " + car + " added to queue (for row " + (stackNum+1) + ")");

        // 3. If row has space, remove from queue and park
        Car carToPark = entranceQueue.dequeue();  //O(1)
        if (parkingStacks[stackNum].push(carToPark))  //O(1)
        {
            System.out.println("✓ Car " + carToPark + " parked in row " + (stackNum+1));
            return true;
        }
        return false;
    }

    /**
     *  A car pulls out of queue and park
     * O(n)
     */
    private boolean processOneCarFromQueue()
    {
        if (entranceQueue.isEmpty()){return false;}  //O(1)

        Car carToPark = entranceQueue.dequeue();  //O(1)

        for (int i = 0; i < numStacks; i++)  //O(n)
        {
            if (!parkingStacks[i].isFull())  //O(1)
            {
                parkingStacks[i].push(carToPark);  //O(1)
                System.out.println("✓ Car " + carToPark + " parked in row " + (i+1));
                return true;
            }
        }

        System.out.println("ERROR: Parking was not full but no space found!");
        return false;
    }

    /**
     * Queue processing - only after the car leaves (when a space is created)
     * returns true if at least one car is parked
     * O(n*q)
     */
    private boolean processQueueAfterExit()
    {
        if (entranceQueue.isEmpty()){return false;}  //O(1)

        boolean anyParked = false;  //O(1)

        while (!entranceQueue.isEmpty() && !isParkingFull())  //O(q)
        {
            Car carToPark = entranceQueue.dequeue();  //O(1)

            if (carToPark == null)  //O(1)
            {
                System.out.println("Warning: Null car found in queue, skipping...");
                continue;
            }

            if (!carIds.containsKey(carToPark.getCarId()))  //O(1)
            {
                System.out.println("Warning: Car " + carToPark.getCarId() + " not in ID map, skipping...");
                continue;
            }

            boolean parked = false;  //O(1)

            for (int i = 0; i < numStacks; i++)  //O(n)
            {
                if (!parkingStacks[i].isFull())  //O(1)
                {
                    parkingStacks[i].push(carToPark);  //O(1)
                    System.out.println("✓ Car " + carToPark + " parked in row " + (i+1));
                    anyParked = true;
                    parked = true;
                    break;
                }
            }
            if (!parked)  //O(1)
            {
                System.out.println("Warning: Car " + carToPark + " could not be parked!");
                break;
            }
        }
        return anyParked;
    }

    // ==== 2. Search Operation ====

    /**
     * Find car by license plate
     * Returns Pair(stackIndex, position) or (-1, -1) if not found
     * Time Complexity: O(n * m) where n=number of rows, m=capacity per row
     */
    public Pair findCar(String carId)
    {
        System.out.println("Searching for car: " + carId);

        for (int stackIndex = 0; stackIndex < numStacks; stackIndex++)  //O(n)
        {
            Node current = parkingStacks[stackIndex].getTop();
            int nodeIndex = 0; // Position in stack (0 = top)

            while (current != null)  //O(m)
            {
                if (current.getData().getCarId().equals(carId))  //O(1)
                {
                    // Node?
                    System.out.println("Car " + carId + " found in row " +
                            (stackIndex+1) + ", " + (nodeIndex+1) + "th Node");
                    return new Pair(stackIndex, nodeIndex);
                }
                current = current.getNext();
                nodeIndex++;
            }
        }
        System.out.println("Car " + carId + " not found");
        return new Pair(-1, -1);
    }

    // ==== 3. Exit Operation ====

    /**
     * Remove car only if it's at the front of a row
     * only if the car is the  first node in the stack
     * Average case = O(n)
     * Worst case = O(n + nq) = O(n*q)
     */
    public boolean removeCarFromStackFront(String carId)
    {
        System.out.println("\n[REMOVE] Request to exit car: " + carId);

        // Check if car exists in system
        if (!carIdExists(carId))  //O(1)
        {
            System.out.println("  ✗ Car " + carId + " does not exist in the system");
            return false;
        }

        for (int i = 0; i < numStacks; i++)  //O(n)
        {
            LinkedListStack stack = parkingStacks[i];

            if (!stack.isEmpty())  //O(1)
            {
                Car topCar = stack.peek();  //O(1)

                // If car is at top of this row
                if (topCar != null && topCar.getCarId().equals(carId))  //O(1)
                {
                    System.out.println("  Found " + carId + " at top of row " + (i+1));
                    System.out.print("  Row " + (i+1) + " before: ");
                    stack.display();

                    // Remove car
                    Car removed = stack.pop();  //O(1)

                    // Confirm correct car was removed
                    if (removed != null && removed.getCarId().equals(carId))  //O(1)
                    {
                        System.out.println("  ✓ Car " + removed + " successfully exited from row " + (i+1));
                        System.out.print("  Row " + (i+1) + " after: ");
                        stack.display();

                        // Remove car ID from map
                        removeCarId(carId);  //O(1)

                        // Process queue after removal
                        processQueueAfterExit();  //O(n*q)
                        return true;
                    }
                    else  //O(1)
                    {
                        System.out.println("  ✗ Error: Wrong car was removed!");
                        if (removed != null){stack.push(removed);}
                        return false;
                    }
                }
            }
        }

        System.out.println("  ✗ Car " + carId + " is not at the front of any row");
        return false;
    }

    // ==== 4. Merge Sort Operation ====

    /**
     * Sort a specific stack using recursive Merge Sort
     * Time Complexity: O(m log m) where m is number of cars in stack
     */
    public void sortStack(int stackNumber)
    {
        if (stackNumber < 0 || stackNumber >= numStacks)  //O(1)
        {
            System.out.println("Invalid stack number: " + (stackNumber+1));
            return;
        }

        LinkedListStack stack = parkingStacks[stackNumber];

        if (stack.getSize() <= 1)  //O(1)
        {
            System.out.println("Stack " + (stackNumber+1) + " has " + stack.getSize() + " cars, no need to sort");
            return;
        }

        System.out.println("Sorting stack " + (stackNumber+1) + " with " + stack.getSize() + " cars using Merge Sort");

        Node sortedHead = mergeSort(stack.getTop());  //O(m log m)

        // Update stack top with sorted list
        // We need to reverse because stack stores from top to bottom
        Node reversed = reverseLinkedList(sortedHead);  //O(m)

        // Create new stack with sorted cars
        LinkedListStack sortedStack = new LinkedListStack(stackCapacity);  //O(m)
        Node current = reversed;
        while (current != null)  //O(m)
        {
            sortedStack.push(current.getData());  //O(1)
            current = current.getNext();
        }

        // Replace the old stack with sorted one
        parkingStacks[stackNumber] = sortedStack;  //O(1)

        System.out.println("Stack " + (stackNumber+1) + " sorted successfully");
    }

    //Recursive Merge Sort for linked list
    //O(m log m)
    private Node mergeSort(Node head)
    {
        if (head == null || head.getNext() == null){return head;}  //O(1)

        // Find middle - O(m)
        Node middle = getMiddle(head);
        Node nextOfMiddle = middle.getNext();

        // Split the list - O(1)
        middle.setNext(null);

        // Recursively sort both halves - 2T(m/2)
        Node left = mergeSort(head);
        Node right = mergeSort(nextOfMiddle);

        // Merge sorted halves - O(m)
        return merge(left, right);
    }

    //Get middle node of linked list
    //O(m)
    private Node getMiddle(Node head)
    {
        if (head == null){return head;}

        Node slow = head;
        Node fast = head.getNext();

        while (fast != null && fast.getNext() != null)  //O(m)
        {
            slow = slow.getNext();  //O(1)
            fast = fast.getNext().getNext();  //O(1)
        }
        return slow;
    }

    //Merge two sorted linked lists
    //O(m)
    private Node merge(Node left, Node right)
    {
        if (left == null) return right;  //O(1)
        if (right == null) return left;  //O(1)

        Node result;

        // Compare car IDs
        //O(1)
        if (left.getData().getCarId().compareTo(right.getData().getCarId()) <= 0)
        {
            result = left;
            result.setNext(merge(left.getNext(), right));  //O(m)
        }
        else
        {
            result = right;
            result.setNext(merge(left, right.getNext()));  //O(m)
        }
        return result;
    }

    //Reverse linked list, for stack order
    //O(m)
    private Node reverseLinkedList(Node head)
    {
        Node prev = null;
        Node current = head;
        Node next = null;

        while (current != null)  //O(m)
        {
            //O(1)
            next = current.getNext();
            current.setNext(prev);
            prev = current;
            current = next;
        }
        return prev;
    }

    // ==== 5. Move Between Stacks ====

    /**
     * All Cars in stack i are moved to j
     * if there is a shortfall in j : the remainder goes to stacks j+1 , j+2 , ...
     * At the end, stack i must be empty
     * Worst case: O(m × n)
     * Average case: O(m)
     */
    public void moveBetweenStacks(int fromStack, int toStack)
    {
        // Validate stack numbers
        //O(1)
        if (fromStack < 0 || fromStack >= numStacks || toStack < 0 || toStack >= numStacks)
        {
            System.out.println("Invalid stack numbers: from=" + (fromStack+1) + ", to=" + (toStack+1));
            return;
        }

        if (fromStack == toStack)  //O(1)
        {
            System.out.println("Cannot move to same stack");
            return;
        }

        LinkedListStack source = parkingStacks[fromStack];
        System.out.println("Moving cars from row " + (fromStack+1) + " to row " + (toStack+1));
        System.out.println("Source row has " + source.getSize() + " cars");

        int movedCount = 0;
        int currentTarget = toStack;

        // Move all cars from source stack
        while (!source.isEmpty())  //O(m)
        {
            Car car = source.pop();  //O(1)
            boolean placed = false;

            // place in current target stack (j)
            //O(1)
            if (currentTarget < numStacks && !parkingStacks[currentTarget].isFull())
            {
                parkingStacks[currentTarget].push(car);
                System.out.println("  Moved to row " + (currentTarget+1) + ": " + car);
                placed = true;
                movedCount++;
            }
            // If current target is full, try the next stacks (j+1, j+2, ...)
            else
            {
                int nextStack = currentTarget + 1;
                while (nextStack < numStacks && !placed)  //O(n)
                {
                    if (!parkingStacks[nextStack].isFull())  //O(1)
                    {
                        parkingStacks[nextStack].push(car);  //O(1)
                        System.out.println("  Moved to adjacent row " + (nextStack+1) + ": " + car);
                        placed = true;
                        movedCount++;
                        currentTarget = nextStack; // Update current target
                    }
                    nextStack++;
                }
            }
            // If no space found in any stack (j, j+1, j+2, ...), return car to source
            if (!placed)
            {
                source.push(car);
                System.out.println("  No space found for car: " + car + ", returned to source");
                break;
            }
        }
        // Final report
        if (source.isEmpty())
        {
            System.out.println("Successfully moved " + movedCount + " cars. Source row " + (fromStack+1) + " is now empty.");
        }
        else
        {
            System.out.println("Partially moved " + movedCount + " cars. Source row " + (fromStack+1) + " still has " + source.getSize() + " cars.");
        }
    }

    // ==== Information & Status Methods ====

    // Get total available spaces
    //O(n)
    public int getAvailableSpace()
    {
        int available = 0;
        for (LinkedListStack stack : parkingStacks)  //O(n)
        {
            available += (stack.getCapacity() - stack.getSize());  //O(1)
        }
        return available;
    }

    //Get total number of cars in parking (not in queue)
    //O(n)
    public int getTotalCars()
    {
        int total = 0;
        for (LinkedListStack stack : parkingStacks)
        {
            total += stack.getSize();  //O(1)
        }
        return total;
    }

    //Check if parking is full (ignoring queue)
    //O(n)
    public boolean isParkingFull(){return getAvailableSpace() == 0;}

    public int getNumStacks(){return numStacks;}  //O(1)

    public int getStackCapacity(){return stackCapacity;}  //O(1)

    public LinkedListStack getStack(int index)  //O(1)
    {
        if (index >= 0 && index < numStacks){return parkingStacks[index];}
        return null;
    }

    public MyQueue getEntranceQueue(){return entranceQueue;}  //O(1)

    public int getQueueSize(){return entranceQueue.getSize();}  //O(1)

    // ==== Display Status ====

    //Display complete parking status
    //O(n * m + q)
    public void displayStatus()
    {
        //O(n)
        System.out.println("\n" + "=".repeat(60));
        System.out.println("PARKING LOT STATUS");
        System.out.println("=".repeat(60));

        System.out.println("General Information:");
        System.out.println("  • Number of rows: " + numStacks);
        System.out.println("  • Capacity per row: " + stackCapacity);
        System.out.println("  • Total cars parked: " + getTotalCars());
        System.out.println("  • Available parking spaces: " + getAvailableSpace());
        System.out.println("  • Cars waiting in queue: " + entranceQueue.getSize());
        System.out.println("  • Parking status: " + (isParkingFull() ? "FULL" : "AVAILABLE"));

        System.out.println("\nParking Rows (from top to bottom):");
        for (int i = 0; i < numStacks; i++)  //O(n)
        {
            System.out.print("  Row " + (i+1) + " [" +
                    parkingStacks[i].getSize() + "/" +
                    parkingStacks[i].getCapacity() + "]: ");

            Node current = parkingStacks[i].getTop();
            if (current == null){System.out.println("EMPTY");}
            else
            {
                while (current != null)  //O(m)
                {
                    System.out.print("[" + current.getData() + "] ");
                    current = current.getNext();
                }
                System.out.println();
            }
        }

        System.out.println("\nEntrance Queue (waiting cars):");
        if (entranceQueue.isEmpty()){System.out.println("  [Empty]");}
        else
        {
            System.out.print("  ");
            // Display first few cars in queue
            Node current = entranceQueue.getFront();
            int count = 0;
            while (current != null && count < 5)   //O(min(q , 5))
            {
                System.out.print(current.getData());
                if (current.getNext() != null){System.out.print(" ← ");}
                current = current.getNext();
                count++;
            }
            if (entranceQueue.getSize() > 5)
            {
                System.out.print(" ... (+" + (entranceQueue.getSize() - 5) + " more)");
            }
            System.out.println();
        }
        System.out.println("=".repeat(60));
    }
}
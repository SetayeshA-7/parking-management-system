# Parking Management System - Data Structures Project

## Table of Contents
1. [Project Overview](#1-project-overview)
2. [System Architecture](#2-system-architecture)
3. [Core Operations](#3-core-operations)
4. [Time Complexity Analysis](#4-time-complexity-analysis)
5. [Implementation Details](#5-implementation-details)
6. [Testing Strategy](#6-testing-strategy)
7. [GUI Features](#7-gui-features)
8. [Technical Design](#8-technical-design)
9. [Project Requirements](#9-project-requirements)
10. [Conclusion](#10-conclusion)

## 1. Project Overview

A complete parking lot management system implemented in Java that simulates real parking operations using core data structures. The system implements **all 5 required operations** from the project specification.

### ✅ Implemented Operations:
1. Vehicle Entry - Two parking strategies
2. Search Operation - Find car by license plate
3. Exit Operation - Remove from front only (LIFO)
4. Sorting Operation - Merge Sort on stacks
5. Stack Transfer - Move cars between rows with overflow handling


## 2. System Architecture

### Core Components

| Component           | File            | Purpose              | Key Features                          |
|---------------------|-----------------|----------------------|---------------------------------------|
| Vehicle Model       | Car.java        | Represents a car     | Unique ID, toString()                 |
| Linked List Node    | Node.java       | Basic building block | Generic data container                |
| Position Container  | Pair.java       | Stores location      | (row, position) coordinates           |
| Queue (FIFO)        | MyQueue.java    | Entrance management  | enqueue(), dequeue(), O(1) operations |
| Stack (LIFO)        |LinkedListStack.j| Parking rows         | push(), pop(), capacity-limited       |
| Main System         | ParkingLot.java | Core logic           | All 5 operations, queue management    |
| Graphical Interface | ParkingGUI.java | User interface       | Real-time visualization               |

### System Flow
```
       +---------------+
       |    Entrance   |
       +-------+-------+
               |
               v
       +-------+-------+
       |  Queue (FIFO) |  ← Cars wait here when parking is full
       +-------+-------+
               |
      +--------+--------+
      ↓                 ↓
+-----+-----+   +-----+-----+
| Available |   | Parking   |
|   Row     |   |   Full    |
+-----+-----+   +-----------+
      |
      v
+-----+-----+
| Parking   |
|   Row     |  (Stack - LIFO)
+-----------+
```

### Class Relationships
ParkingLot (1)      ---> (n) LinkedListStack  [Array of stacks]
ParkingLot (1)      ---> (1) MyQueue          [Entrance queue]
MyQueue (1)         ---> (*) Node             [Linked list implementation]
LinkedListStack (1) ---> (*) Node             [Linked list implementation]
Node (1)            ---> (1) Car              [Data storage]

## 3. Core Operations

### 3.1 Vehicle Entry Operations

#### Method A: `parkCarToFirstAvailable(Car car)`
- Behavior: Parks car in first available row
- Time Complexity: O(n) where n = number of rows
- Process:
  1. Check for duplicate car ID (O(1) with HashMap)
  2. If parking full → add to queue
  3. Find first non-full row and park
  4. Add car ID to tracking system

#### Method B: `parkCarToStack(Car car, int stackNum)`
- Behavior: Parks car in specific row
- Time Complexity: O(1)
- Process:
  1. Validate row number
  2. Check if row has space
  3. Park directly in specified row
  4. Return false if row is full

### 3.2 Search Operation: `findCar(String carId)`
- Behavior: Finds car by license plate
- Time Complexity: O(n×m) - linear search
- Process:
  1. Search all rows sequentially
  2. Search each stack from top to bottom
  3. Return `Pair(row, position)` if found
  4. Return `Pair(-1, -1)` if not found
- Position: 0 = top of stack (most recently parked)

### 3.3 Exit Operation: `removeCarFromStackFront(String carId)`
- Behavior: Removes car only from front of row (LIFO constraint)
- Time Complexity: O(n×q) worst case
- Process:
  1. Search all rows for car at top position
  2. If found at top → remove with `pop()`
  3. Remove car ID from tracking system
  4. Process queue to park waiting cars
- Constraint: Car must be at top of stack to exit

### 3.4 Sorting Operation: `sortStack(int stackNumber)`
- Behavior: Sorts cars in a specific row using Merge Sort
- Time Complexity: O(m log m)
- Algorithm: Recursive Merge Sort on linked list
- Process:
  1. Get linked list from stack
  2. Apply merge sort recursively
  3. Sort by car ID (lexicographically)
  4. Rebuild stack with sorted cars
- Features: Stable sort, preserves stack structure

### 3.5 Stack Transfer: `moveBetweenStacks(int from, int to)`
- Behavior: Moves all cars from source to target row
- Time Complexity: O(m×n) worst case
- Process:
  1. Pop cars from source stack
  2. Try to push to target stack
  3. If target full → try adjacent stacks (to+1, to+2, ...)
  4. Continue until source stack is empty
- Overflow Handling: Uses neighboring rows when target is full

## 4. Time Complexity Analysis

| Operation        | Method                      | Worst Case | Average Case | Space | Description                          |
|------------------|-----------------------------|------------|--------------|-------|--------------------------------------|
| Entry (Auto)     | `parkCarToFirstAvailable()` | O(n)       | O(n)         | O(1)  | Linear search through n rows         |
| Entry (Specific) | `parkCarToStack()`          | O(1)       | O(1)         | O(1)  | Direct array access                  |
| Search           | `findCar()`                 | O(n×m)     | O(n×m/2)     | O(1)  | Linear search in n×m positions       |
| Exit             | `removeCarFromStackFront()` | O(n×q)     | O(n)         | O(1)  | Search n rows + process q queue cars |
| Sort             | `sortStack()`               | O(m log m) | O(m log m)   | O(m)  | Merge sort on m elements             |
| Move             | `moveBetweenStacks()`       | O(m×n)     | O(m)         | O(1)  | Move m cars, search n rows for space |

Variables:
- n = number of parking rows
- m = capacity per row
- q = number of cars in queue

Key Observations:
- Entry operations are efficient (O(n) or O(1))
- Search is O(n×m) due to linear scanning
- Merge Sort provides optimal O(m log m) for sorting
- Queue processing after exit is O(n×q) in worst case

## 5. Implementation Details

### 5.1 Data Structure Implementations

#### Queue (MyQueue.java)
```java
public class MyQueue {
    private Node front;  // First car in queue
    private Node rear;   // Last car in queue
    private int size;

    // O(1) operations
    public void enqueue(Car car) { ... }
    public Car dequeue() { ... }
    public boolean isEmpty() { ... }
}
```

#### Stack (LinkedListStack.java)
```java
public class LinkedListStack {
    private Node top;     // Top of stack (most recent)
    private int size;
    private int capacity; // Maximum cars per row

    // O(1) operations
    public boolean push(Car car) { ... }
    public Car pop() { ... }
    public boolean isFull() { ... }
}
```

### 5.2 Main System (ParkingLot.java)
```java
public class ParkingLot {
    // Core components
    private MyQueue entranceQueue;           // FIFO queue for arriving cars
    private LinkedListStack[] parkingStacks; // Array of LIFO stacks
    private HashMap<String, Boolean> carIds; // Track existing car IDs

    // Configuration
    private int numStacks;    // Number of rows
    private int stackCapacity; // Cars per row

    // All 5 operations implemented here
}
```

### 5.3 Queue Processing Logic
```java
private boolean processQueueAfterExit() {
    // Called after a car exits
    // Parks waiting cars if space available
    // Returns true if any car was parked
}
```

### 5.4 Merge Sort Implementation
```java
private Node mergeSort(Node head) {
    // Recursive merge sort on linked list
    // 1. Find middle
    // 2. Recursively sort halves
    // 3. Merge sorted halves
    // Time: O(m log m)
}
```

## 6. Testing Strategy

### 6.1 Test Classes
| Test File           | Purpose                | Key Tests                     |
|---------------------|------------------------|-------------------------------|
| Test.java           | Basic stack operations | push, pop, isEmpty, isFull    |
| Test1.java          | LIFO exit constraint   | Front-only removal validation |
| Test2.java          | Queue processing       | Edge cases, null handling     |
| TestFixed.java      | Fixed scenarios        | Move between stacks, sorting  |
| TestParkingLot.java | Full integration       | All 5 operations combined     |

### 6.2 Test Coverage
- ✅ Empty/Full States: Parking empty, partially full, completely full
- ✅ Queue Behavior: Cars wait when parking full, process when space available
- ✅ Error Handling: Invalid inputs, duplicate IDs, boundary conditions
- ✅ LIFO Constraint: Cars can only exit from front of row
- ✅ Algorithm Validation: Merge sort produces correct results
- ✅ Overflow Handling: Cars distributed to adjacent rows when target full
- ✅ GUI Operations: All functions work through graphical interface

### 6.3 Sample Test Scenarios
1. Basic Parking: Park 5 cars when capacity is 6
2. Full Parking: Park cars beyond capacity (queue forms)
3. LIFO Validation: Try to remove car from middle of stack (should fail)
4. Merge Sort: Sort stack with random car IDs
5. Stack Transfer: Move cars between rows with various fullness levels

## 7. GUI Features (ParkingGUI.java)

### 7.1 Interface Components
- Real-time Visualization: Live display of all parking rows
- Control Panel: Buttons for all 5 operations
- Operation Log: Timestamped history of all actions
- Status Display: Current capacity, queue length, available spaces
- Progress Bars: Visual indication of row occupancy

### 7.2 Operations Available in GUI
1. Park Car - Automatically or in specific row
2. Find Car - Search by license plate
3. Remove Car - Exit from front of row
4. Sort Stack - Apply merge sort to any row
5. Move Cars - Transfer between rows
6. Utilities - Reset, add random cars, refresh

### 7.3 Technical Implementation
- Framework: Java Swing
- Layout Managers: BoxLayout, GridLayout, BorderLayout
- Components: JButton, JTextArea, JProgressBar, JPanel
- Event Handling: ActionListener for all user interactions
- Real-time Updates: GUI refreshes after every operation

### 7.4 Visual Design
- Color Coding: Green = available, Red = full, Orange = partially full
- Row Display: Shows cars from top to bottom (stack order)
- Queue Display: Shows waiting cars in arrival order
- Statistics Panel: Live updates of system status

## 8. Technical Design

### 8.1 Data Structure Choices

#### Why Linked List for Stacks?
- Dynamic Sizing: No fixed array size limitations
- Efficiency: O(1) push/pop operations
- Memory: Allocates only needed nodes
- Project Requirement: Must use linked list implementation

#### Why Queue for Entrance?
- Realistic Model: Cars arrive in FIFO order
- Fairness: First-come, first-served policy
- Simplicity: Matches real-world parking lot behavior

#### Why HashMap for ID Tracking?
- Efficiency: O(1) duplicate checking
- Simplicity: Easy to add/remove IDs
- Reliability: Prevents duplicate car entries

### 8.2 LIFO Constraint Design
- Real-world Simulation: Cars blocked by others cannot exit
- Implementation: Only `pop()` from stack top is allowed
- Validation: `removeCarFromStackFront()` checks if car is at top
- Consequence: May require moving cars to access deeper ones

### 8.3 Algorithm Selection

#### Merge Sort for Stack Sorting
- Why Merge Sort?:
  - Optimal for linked lists (O(m log m))
  - Stable algorithm (preserves order of equal elements)
  - Recursive implementation (project requirement)
  - Well-suited for linked list data structure

#### Linear Search for Finding Cars
- Why Linear Search?:
  - Simple to implement and understand
  - Predictable performance (O(n×m))
  - Suitable for small to medium parking lots
  - No additional data structures needed

#### Round-robin Queue Distribution
- Why Round-robin?:
  - Fair distribution of waiting cars
  - Prevents any single row from filling too quickly
  - Balances load across all rows
  - Simple to implement

### 8.4 Error Handling Strategy
1. Input Validation: Check all parameters for null/validity
2. Boundary Checking: Validate row numbers, capacities
3. Duplicate Prevention: Ensure unique car IDs
4. State Checking: Verify parking/queue states before operations
5. Graceful Failure: Informative error messages, no crashes

### 8.5 Memory Management
- Linked Lists: Dynamic allocation, only for existing cars
- Array of Stacks: Fixed size based on initial configuration
- HashMap: Grows with number of cars, shrinks when cars leave
- GUI Components: Managed by Swing framework

## 9. Project Requirements

### 9.1 Requirements from Project Specification
| Requirement                   |Status| Implementation                               |
|-------------------------------|------|----------------------------------------------|
| Queue for entrance            |  ✅  | `MyQueue.java` - FIFO implementation         |
| Stack with Linked List        |  ✅  | `LinkedListStack.java` - LIFO with nodes     |
| 5 operations implemented      |  ✅  | All in `ParkingLot.java`                     |
| Merge Sort recursive          |  ✅  | `sortStack()` uses recursive merge sort      |
| Move between stacks           |  ✅  | `moveBetweenStacks()` with overflow handling |
| Time complexity documentation |  ✅  | Comments above each method                   |
| No external libraries         |  ✅  | All data structures implemented manually     |
| Comprehensive testing         |  ✅  | 5 test classes with full coverage            |
| Graphical interface           |  ✅  | `ParkingGUI.java` with all features          |

### 9.2 Additional Features Implemented
1. Car ID Uniqueness: Prevents duplicate entries using HashMap
2. Queue Management: Automatic processing when space available
3. Overflow Handling: Smart distribution to adjacent rows
4. Real-time GUI: Live updates and visualization
5. Error Prevention: Comprehensive input validation
6. Performance Metrics: Time complexity analysis for all operations

### 9.3 Technical Requirements Met
- ✅ Data Structures: Queue, Stack, Linked List, HashMap
- ✅ Algorithms: Merge Sort, Linear Search, Round-robin
- ✅ Time Complexity: Documented and optimized
- ✅ Code Quality: Clean structure, proper comments
- ✅ Testing: Comprehensive test suite
- ✅ Documentation: Complete technical documentation
- ✅ User Interface: Functional and intuitive GUI

## 10. Conclusion

### 10.1 Project Success
This project successfully implements all requirements specified in the Data Structures course project. The system:

1. Models Real Parking Operations: Using appropriate data structures
2. Implements All 5 Required Operations: With correct algorithms
3. Provides Comprehensive Testing: Validates all functionality
4. Includes User Interface: For practical demonstration
5. Documents Time Complexity: For academic analysis

### 10.2 Educational Value
The project demonstrates practical application of:
- Queues and Stacks in real-world scenarios
- Linked Lists as fundamental building blocks
- Sorting Algorithms (Merge Sort) on custom data structures
- Time Complexity Analysis for algorithm evaluation
- Software Engineering Practices: Testing, documentation, GUI design

### 10.3 Technical Achievements
- ✅ All data structures implemented from scratch
- ✅ All algorithms optimized for performance
- ✅ Comprehensive error handling and validation
- ✅ Real-time graphical visualization
- ✅ Complete test coverage
- ✅ Professional documentation

### 10.4 Future Enhancements (Optional)
While the project meets all requirements, potential enhancements include:
1. Database persistence for parking state
2. Multi-threading for concurrent operations
3. Web-based interface for remote access
4. Advanced algorithms for optimal parking
5. Integration with payment systems
6. Camera-based license plate recognition

# Installation and Execution Guide

## Prerequisites
- Java Development Kit (JDK) version 8 or higher
- IDE (Optional): IntelliJ IDEA, Eclipse, or VS Code
- Operating System: Windows, macOS, or Linux

## Execution Methods

### Method 1: Command Line Execution

#### Step 1: Download or Clone the Project
```
git clone <repository-url>
cd parking-management-system
```

#### Step 2: Compile All Java Files
```
javac *.java
```

#### Step 3: Run Different Tests

Basic Stack Test:
```
java Test
```

Front-only Exit Test:
```
java Test1
```

Complete Parking Lot Test:
```
java TestParkingLot
```

Graphical User Interface:
```
java ParkingGUI
```

### Method 2: Execution in IDE

#### IntelliJ IDEA:
1. Open the project as a Java project
2. Ensure JDK is configured
3. To run GUI, execute the `ParkingGUI` class
4. To run tests, execute any of the Test classes

#### Eclipse:
1. File → New → Java Project
2. Select Existing Sources
3. Choose project folder
4. Right-click on desired class → Run As → Java Application

## Project File Structure

```
parking-management-system/
│
├── Car.java              # Car model
├── Node.java             # Linked List Node
├── Pair.java             # Position container
├── MyQueue.java          # Queue implementation
├── LinkedListStack.java  # Stack implementation with Linked List
├── ParkingLot.java       # Main parking logic
├── ParkingGUI.java       # Graphical User Interface
│
├── Test.java             # Basic stack test
├── Test1.java            # Front-only exit test
├── Test2.java            # Queue tests
├── TestFixed.java        # Fixed scenario tests
├── TestParkingLot.java   # Complete parking test
│
└── FINAL_DOCUMENTATION.md  # Complete documentation
```

## Initial Configuration

### Changing Parking Lot Size
If you want to change parking lot dimensions:

In GUI: Default is 4 rows with capacity 5 cars per row.

In code: Find this line in `ParkingGUI` class:
```java
parkingLot = new ParkingLot(4, 5);  // Parameters: (number of rows, capacity per row)
```

## Sample Tests

### Quick Test:
```java
// Create parking with 3 rows, 3 cars capacity each
ParkingLot parking = new ParkingLot(3, 3);

// Parking cars
parking.parkCarToFirstAvailable(new Car("ABC123"));
parking.parkCarToFirstAvailable(new Car("XYZ789"));

// Display status
parking.displayStatus();
```

## Troubleshooting

### Issue 1: `ClassNotFoundException` Error
Cause: Class files not compiled
Solution: First compile all files:
```
javac *.java
```

### Issue 2: `NoClassDefFoundError`
Cause: JDK not installed or outdated version
Solution: Check JDK version:
```
java -version
javac -version
```

### Issue 3: GUI Window Doesn't Open
Cause: Graphical environment may not be supported
Solution: Use text-based tests on servers or non-GUI environments

### Issue 4: Error Running Multiple Tests Simultaneously
Solution: Run each test separately

## Useful Commands

### Quick Compilation:
```bash
javac *.java 2> errors.txt
```

### Run Specific Test:
```bash
java TestParkingLot > output.txt  # Output saved to file
```

### Check Code Syntax:
```bash
javac -Xlint:all *.java
```

## System Features

### In Graphical Interface:
1. Left Control Panel: All 5 operations
2. Live Parking Display: Visual status of each row
3. Operation Log: History of all actions
4. Status Bar: Real-time statistical information

### In Text Version:
- `displayStatus()` shows complete status
- All operations available through `ParkingLot` class methods

## Important Notes

1. Car IDs Must Be Unique: System doesn't allow duplicate car IDs
2. Exit Only From Row Front: Car can only exit if it's at the front of a row
3. Entrance Queue: When parking is full, cars wait in queue
4. Sorting: Only based on license plate

## Support

To report issues or questions:
1. Save error in `errors.txt` file
2. Note inputs that caused the error
3. Check JDK version

## Quick Start

```bash
# 1. Download project
git clone <repo-url>

# 2. Navigate to project folder
cd parking-management-system

# 3. Compile
javac *.java

# 4. Run GUI
java ParkingGUI

# Or run complete test
java TestParkingLot
```

Estimated Setup Time: Less than 2 minutes

✅ System Ready to Run! Execute `java ParkingGUI` to see the graphical interface or `java TestParkingLot` to run the complete test.

**Project successfully completed all Data Structures course requirements**
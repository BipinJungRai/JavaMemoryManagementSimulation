package com1032.cw;

public class Main {

    public static void main(String[] args) {

        System.out.println("Start Component B.1");
        
        try {
        
          // Create a new Memory object with 1024 total memory size and 124 block size
        Memory memory = new Memory(1024, 124);

        // Display the initial state of the memory
        memory.memoryState();

        // Create three new Process objects with specified parameters
        Process p1 = new Process("1, 100, 200, 20");
        Process p2 = new Process("2, 70, 87, 20, 55");
        Process p3 = new Process("3, 10, 260, 40, 10, 70");

        // Display the segment table of process p1
        p1.segmentTable();
        
        // Allocate segment [P1, S0] to the main memory
        System.out.println("Add Segment [P1, S0] to Main Memory ");
        System.out.println("+ State Before");
        memory.allocateSegment(p1, p1.getSegments().get(0));
        memory.memoryState();

        p1.segmentTable();

        // Allocate process p1 to the main memory
        memory.allocate(p1);

        System.out.println("- State After");
        memory.memoryState();

        p1.segmentTable();

        // Resize segment of process p1
        System.out.println("Resizing Process " + p1.toString());
        memory.resize(p1, "10, -100, 20, -10");
        memory.memoryState();
        
        p1.segmentTable();

        // Deallocate segment [P1, S0]
        System.out.println("Deallocating Segment [P1, S0]");
        System.out.println("+ State Before");
        memory.deallocate(p1, p1.getSegments().get(0));
        memory.memoryState();

        p1.segmentTable();

        // Deallocate process p1
        System.out.println("Deallocating Process P1");
        System.out.println("+ State Before");
        memory.deallocate(p1);
        memory.memoryState();
        
        p1.segmentTable();
        
        System.out.println("End Component B.1");
        
        System.out.println("Start B.3");
        
     // Run memory tests on each process
        System.out.println("Running Memory Tests:");
        memory.runMemoryTests(p1);
        memory.runMemoryTests(p2);
        memory.runMemoryTests(p3);
        
        p1.segmentTable();
        p2.segmentTable();
        p3.segmentTable();
        
        System.out.println("End B.3");
        } catch (Exception e) {
          // Handle any exceptions that occur
          e.printStackTrace();
        }
    }
}

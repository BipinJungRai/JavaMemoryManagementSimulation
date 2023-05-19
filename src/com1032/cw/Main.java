package com1032.cw;

public class Main {

  public static void main(String[] args) {

    System.out.println("Start Component B.1");

    Memory memory = new Memory(1024, 124);

    memory.memoryState();

    Process p1 = new Process("1, 100, 200, 20");
    Process p2 = new Process("2, 70, 87, 20, 55");
    Process p3 = new Process("3, 10, 260, 40, 10, 70");

    p1.segmentTable();

    System.out.println("Add Segment [P1, S0] to Main Memory ");
    System.out.println("+ State Before");
      memory.allocateSegment(p1, p1.getSegments().get(0));
      memory.memoryState();

      p1.segmentTable();

      memory.allocate(p1);

      System.out.println("- State After");
      memory.memoryState();

      p1.segmentTable();

      // Resizing the segment
      System.out.println("Resizing Process " + p1.toString());
      memory.resize(p1, "10, -100, 20, -10");
      memory.memoryState();
      p1.segmentTable();

      // Deallocating a specific segment
      System.out.println("Deallocating Segment [P1, S0]");
      System.out.println("+ State Before");
      memory.deallocate(p1, p1.getSegments().get(0));
      memory.memoryState();

      p1.segmentTable();

      // Deallocating a process
      System.out.println("Deallocating Process P1");
      System.out.println("+ State Before");
      memory.deallocate(p1);
      memory.memoryState();

      System.out.println("End Component B.1");

    }

}


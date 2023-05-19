package com1032.cw;

import java.util.ArrayList;
import java.util.List;

public class Memory {
    private int OSsize;
    private int total_size;
    private List<Segment> allocatedSegments;

    public Memory(int size, int os_size) {
        total_size = size;
        OSsize = os_size;
        allocatedSegments = new ArrayList<>();
    }

    public int allocate(Process process) {
        for (Segment segment : process.getSegments()) {
            if (isSegmentAllocated(segment)) {
                System.out.println(
                        "Segment " + segment.getId() + " of process " + process.getPid() + " is already allocated.");
                continue;
            }
            if (isSegmentSizeAvailable(segment.getSize())) {
                allocatedSegments.add(segment);
                System.out.println("Allocated Segment " + segment.getId() + " of process " + process.getPid()
                        + " to main memory.");
            } else {
                System.out.println("Not enough free memory to allocate Segment " + segment.getId() + " of process "
                        + process.getPid() + ".");
            }
        }
        return 1;
    }
    
    public void allocateSegment(Process process, Segment segment) {
        if (isSegmentAllocated(segment)) {
            System.out.println(
                    "Segment " + segment.getId() + " of process " + process.getPid() + " is already allocated.");
            return;
        }
        if (isSegmentSizeAvailable(segment.getSize())) {
            allocatedSegments.add(segment);
            System.out.println(
                    "Allocated Segment " + segment.getId() + " of process " + process.getPid() + " to main memory.");
        } else {
            System.out.println("Not enough free memory to allocate Segment " + segment.getId() + " of process "
                    + process.getPid() + ".");
        }
    }

    public void deallocate(Process process) {
        allocatedSegments.removeIf(segment -> segment.getPid() == process.getPid());
        System.out.println("Deallocated all segments of process " + process.getPid() + " from main memory.");
    }

    public void deallocate(Process process, Segment segment) {
        if (isSegmentAllocated(segment)) {
            allocatedSegments.remove(segment);
            System.out.println("Deallocated Segment " + segment.getId() + " of process " + process.getPid()
                    + " from main memory.");
        } else {
            System.out.println("Segment " + segment.getId() + " of process " + process.getPid()
                    + " is not allocated in main memory.");
        }
  }

    // this method should be Resizing segments of a process. The first allocation of
    // a process creates a baseline,
    // and all other calls to the process will add or remove memory from the
    // segments.
    public void resize(Process process, String resizeString) {
        process.resize(resizeString);
        allocatedSegments.removeIf(segment -> segment.getPid() == process.getPid() && segment.getSize() == 0);
    }

  public void memoryState() {
      System.out.println("Memory State:");
      System.out.println("Total Memory: " + total_size + " bytes");
      System.out.println("OS Reserved Memory: " + OSsize + " bytes");
      for (Segment segment : allocatedSegments) {
          System.out.println(segment.toString());
      }
      System.out.println();
  }

    private boolean isSegmentAllocated(Segment segment) {
        for (Segment allocatedSegment : allocatedSegments) {
            if (allocatedSegment.getId() == segment.getId() && allocatedSegment.getPid() == segment.getPid()) {
                return true;
            }
        }
        return false;
    }

    private boolean isSegmentSizeAvailable(int size) {
        int allocatedMemory = getAllocatedMemory();
        int freeMemory = total_size - allocatedMemory;
        return size <= freeMemory;
    }

    private int getAllocatedMemory() {
        int allocatedMemory = 0;
        for (Segment segment : allocatedSegments) {
            allocatedMemory += segment.getSize();
        }
        return allocatedMemory;
    }
}

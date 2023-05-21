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

    /**
     * Allocates segments of a process in the memory.
     *
     * @param process The process to allocate segments for.
     * @return 1 indicating successful allocation.
     */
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
    
    /**
     * Allocates a specific segment of a process in the memory.
     *
     * @param process The process to allocate the segment for.
     * @param segment The segment to be allocated.
     */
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

    /**
     * Deallocates all segments of a process from the memory.
     *
     * @param process The process to deallocate.
     */
    public void deallocate(Process process) {
        allocatedSegments.removeIf(segment -> segment.getPid() == process.getPid());
        System.out.println("Deallocated all segments of process " + process.getPid() + " from main memory.");
    }

    /**
     * Deallocates a specific segment of a process from the memory.
     *
     * @param process The process to deallocate the segment from.
     * @param segment The segment to be deallocated.
     */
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

    /**
     * Resizes a process by updating its segments' sizes and removes segments with size 0.
     *
     * @param process       The process to resize.
     * @param resizeString  The resize string specifying the new sizes for each segment.
     */
    public void resize(Process process, String resizeString) {
        process.resize(resizeString);
        allocatedSegments.removeIf(segment -> segment.getPid() == process.getPid() && segment.getSize() == 0);
    }

    /**
     * Prints the current memory state.
     */
  public void memoryState() {
      System.out.println("Memory State:");
      System.out.println("Total Memory: " + total_size + " bytes");
      System.out.println("OS Reserved Memory: " + OSsize + " bytes");
      System.out.println("Hole: " + (total_size - getAllocatedMemory() - OSsize));
      for (Segment segment : allocatedSegments) {
          System.out.println(segment.toString());
      }
      System.out.println();
  }

  /**
   * Checks if a segment is already allocated in the memory.
   *
   * @param segment The segment to check.
   * @return true if the segment is already allocated, false otherwise.
   */
    private boolean isSegmentAllocated(Segment segment) {
        for (Segment allocatedSegment : allocatedSegments) {
            if (allocatedSegment.getId() == segment.getId() && allocatedSegment.getPid() == segment.getPid()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if there is enough free memory to allocate a segment of a given size.
     *
     * @param size The size of the segment to be allocated.
     * @return true if there is enough free memory, false otherwise.
     */
    private boolean isSegmentSizeAvailable(int size) {
        int allocatedMemory = getAllocatedMemory();
        int freeMemory = total_size - allocatedMemory;
        return size <= freeMemory;
    }

    /**
     * Calculates the total allocated memory in the memory.
     *
     * @return The total allocated memory in bytes.
     */
    private int getAllocatedMemory() {
        int allocatedMemory = 0;
        for (Segment segment : allocatedSegments) {
            allocatedMemory += segment.getSize();
        }
        return allocatedMemory;
    }
}

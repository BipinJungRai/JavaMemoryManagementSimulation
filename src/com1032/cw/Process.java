package com1032.cw;

import java.util.ArrayList;
import java.util.List;

public class Process {
    private static int pidCounter = 0; 
    private int pid; 
    private SegmentTable segmentTable; 

    public Process(String processString) {
        pid = ++pidCounter; 
        List<Segment> segments = new ArrayList<>(); 

        Parser parser = new Parser();
        ArrayList<String>[] list = parser.parseInputString(processString);

        // Create segments based on the parsed input and add them to the list
        for (int id = 1; id < list.length; id++) {
            int segmentSize = Integer.parseInt(list[id].get(0));
            Segment segment = new Segment(id, segmentSize, pid);
            segments.add(segment);
        }
        segmentTable = new SegmentTable(segments);
    }

    /**
     * Gets the ID of the process.
     *
     * @return The ID of the process
     */
    public int getPid() {
        return pid;
    }

    /**
     * Gets the list of segments belonging to the process.
     *
     * @return The list of segments
     */
    public List<Segment> getSegments() {
        return segmentTable.getSegments();
    }

    /**
     * Resizes the segments of the process based on the resize string.
     *
     * @param resizeString The string specifying the resize operation
     */
    public void resize(String resizeString) {
      Parser parser = new Parser();
      ArrayList<String>[] list = parser.parseInputString(resizeString);

      // Perform resizing for each segment specified in the resize string
      for (int id = 1; id < list.length; id++) {
          int sizeAdjustment = Integer.parseInt(list[id].get(0));
          Segment segment = getSegment(id);
          if (segment != null) {
              int newSize = segment.getSize() + sizeAdjustment;
              if (newSize < 0) {
                  System.out.println("Invalid resize operation. New size is less than zero.");
              } else if (newSize == 0) {
                  segment.setBase(0);  // set base to 0 when deallocating
                  getSegments().remove(segment);
                  System.out.println("Resized Segment " + segment.getId() + " in Process " + getPid() + " (removed).");
              } else {
                  segment.setSize(newSize);
                  System.out.println("Resized Segment " + segment.getId() + " in Process " + getPid());
              }
          } else {
              System.out.println("Segment " + id + " not found in Process " + getPid());
          }
      }
  }


    /**
     * Gets the segment with the specified ID belonging to the process.
     *
     * @param id The ID of the segment
     * @return The segment object, or null if not found
     */
    public Segment getSegment(int id) {
        for (Segment segment : getSegments()) {
            if (segment.getId() == id) {
                return segment;
            }
        }
        return null;
    }

    /**
     * Prints the segment table for the process, displaying information about each segment.
     */
    public void segmentTable() {
   
        System.out.println(segmentTable.toString());
    }

    @Override
    public String toString() {
        return "Process " + pid;
    }
}

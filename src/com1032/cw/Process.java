package com1032.cw;

import java.util.ArrayList;
import java.util.List;

public class Process {
    private static int pidCounter = 0;
    private int pid;
    private List<Segment> segments;

    public Process(String processString) {
        pid = ++pidCounter;
        segments = new ArrayList<>();

        Parser parser = new Parser();
        ArrayList<String>[] list = parser.parseInputString(processString);

        for (int id = 1; id < list.length; id++) {
            int segmentSize = Integer.parseInt(list[id].get(0));
            Segment segment = new Segment(id, segmentSize, pid);
            segments.add(segment);
        }
    }

    public int getPid() {
        return pid;
    }

    public List<Segment> getSegments() {
        return segments;
    }

    public void resize(String resizeString) {
      Parser parser = new Parser();
      ArrayList<String>[] list = parser.parseInputString(resizeString);

      for (int id = 1; id < list.length; id++) {
          int sizeAdjustment = Integer.parseInt(list[id].get(0));
          Segment segment = getSegment(id);
          if (segment != null) {
              int newSize = segment.getSize() + sizeAdjustment;
              if (newSize < 0) {
                  System.out.println("Invalid resize operation. New size is less than zero.");
              } else if (newSize == 0) {
                  segments.remove(segment);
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



    public Segment getSegment(int id) {
        for (Segment segment : segments) {
            if (segment.getId() == id) {
                return segment;
            }
        }
        return null;
    }

    public void segmentTable() {
        System.out.println("Segment Table for Process " + pid + ":");
        for (Segment segment : segments) {
            System.out.println(segment.toString());
        }
        System.out.println();
    }

    @Override
    public String toString() {
        return "Process " + pid;
    }
}

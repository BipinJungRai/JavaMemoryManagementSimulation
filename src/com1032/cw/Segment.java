package com1032.cw;

public class Segment {
  private int id;
  private int size;
  private int pid;

  public Segment(int segmentID, int size, int pid) {
      this.id = segmentID;
      this.size = size;
      this.pid = pid;
    }

    public int getId() {
        return id;
    }

    public int getSize() {
        return size;
    }

    public int getPid() {
        return pid;
    }

    @Override
    public String toString() {
        return "Segment " + id + ": Size=" + size + " bytes, Process=" + pid;
    }

    public void setSize(int size) {
      this.size = size;
  }
}

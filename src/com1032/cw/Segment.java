package com1032.cw;

public class Segment {
    private int id; 
    private int size; 
    private int pid; 
    private boolean valid; 
    private int base;

    public Segment(int segmentID, int size, int pid) {
      this.id = segmentID;
      this.size = size;
      this.pid = pid;
      this.valid = false;
      base = 0;
  }

  public int getBase() {
      return base;
  }

  public void setBase(int base) {
      if (base >= 0) {
          this.base = base;
          setValid(true);
      } else {
          setValid(false); 
          throw new IllegalArgumentException("Base value must be non-negative");
      }
  }

    /**
     * Gets the ID of the segment.
     *
     * @return The ID of the segment
     */
    public int getId() {
        return id;
    }

    /**
     * Gets the size of the segment.
     *
     * @return The size of the segment
     */
    public int getSize() {
        return size;
    }

    /**
     * Gets the ID of the process to which the segment belongs.
     *
     * @return The ID of the process
     */
    public int getPid() {
        return pid;
    }

    /**
     * Checks if the segment is valid (true) or invalid (false).
     *
     * @return true if the segment is valid, false if it is invalid
     */
    public boolean isValid() {
        return valid;
    }

    /**
     * Sets the valid-invalid bit of the segment.
     *
     * @param valid The value to set for the valid-invalid bit (true for valid, false for invalid)
     */
    public void setValid(boolean valid) {
        this.valid = valid;
    }

    @Override
    public String toString() {
        return "Segment " + id + ": Base=" + base + ": Limit=" + size + " bytes, Process=" + pid + ", Valid-Invalid=" + valid;
    }
    
    public String toTableRow() {
      return String.format("| %-8s | %-8s | %-14s | %-6s | %-13s |\n", id, base, size + " bytes", pid, valid);
  }

    /**
     * Sets the size of the segment.
     *
     * @param size The size of the segment
     */
    public void setSize(int size) {
        this.size = size;
    }
}

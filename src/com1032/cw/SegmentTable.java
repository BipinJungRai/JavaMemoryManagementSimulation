package com1032.cw;

import java.util.ArrayList;
import java.util.List;

public class SegmentTable {
    private List<Segment> segments; // List to store segments

    public SegmentTable(List<Segment> seg) {
        this.segments = seg;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Segment Table for Process 1:\n");
        sb.append("+----------+----------+----------------+--------+---------------+\n");
        sb.append("|   ID     |   Base   |     Limit      | Process| Valid-Invalid |\n");
        sb.append("+----------+----------+----------------+--------+---------------+\n");
        for (Segment segment : segments) {
            sb.append(segment.toTableRow());
        }
        sb.append("+----------+----------+----------------+--------+---------------+\n");
        return sb.toString();
    }


    public List<Segment> getSegments() {
      return segments;
    }
}

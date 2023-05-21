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
        sb.append("Segment Table Details:\n");
        for (Segment segment : segments) {
            sb.append(segment.toString()).append("\n");
        }
        return sb.toString();
    }
}

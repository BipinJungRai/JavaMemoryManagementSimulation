package com1032.cw;

import java.util.ArrayList;

public class Parser {

    public Parser() { }

    /**
     * Method to extract the Process id and a list of Segment size with some parameters 
     * @param input_string of the form pid, sid1_size, sid2_size ...
     *        example: 1, 100, 200
     *        or of the form pid, [sid1_size; size1_arg1; size1_arg2, ...], ...
     *        example: 1, [100; 0], [200; 1], [300; 0; 2; 3]
     *        or of the form sid1_size, sid2_size, sid3_size...
     *        example: -30, 40, -10 (for resizing)
     * @return comp, an ArrayList of components from input_string
     *        example: comp[0] = pid and comp[1] = {100, 0} 
     *        or for resizing: comp[0] = {-30}, comp[1] = {40}, comp[2] = {-10}      
     */
    public ArrayList<String>[] parseInputString(String input_string) {
        int size, index;
        ArrayList<String>[] comp;
        size = input_string.split(",").length;
        comp = new ArrayList[size];
        for (int i = 0; i < size; i++) {
            comp[i] = new ArrayList<String>();
        }

        index = 0;
        for (String part : input_string.split(",")) {
            part = part.replace(" ", "");
            if (part.contains("[") && part.contains("]")) {
                part = part.replace(" ", "").replace("[", "").replace("]", "");
                for (String split : part.split(";")) {
                    comp[index].add(split);
                }
            } else {
                comp[index].add(part);
            }
            index++;
        }

        return comp;
    }
}

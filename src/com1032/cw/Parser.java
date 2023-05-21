package com1032.cw;

import java.util.ArrayList;

public class Parser {

    public Parser() { }

    /**
     * Method to extract the Process id and a list of Segment size with some parameters 
     *
     * @param input_string The input string to be parsed
     * @return An ArrayList of components from the input_string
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

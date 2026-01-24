package com.Ques22_01_2025;

import java.util.ArrayList;
import java.util.List;

public class ListQ2 {

    // Write a program to display all elements of a List using for-each loop.
    public static void main(String[] args) {

        // Creating a List
        List<String> names = new ArrayList<>();

        // Adding elements to the List
        names.add("Amit");
        names.add("Rohit");
        names.add("Suresh");
        names.add("Amit"); // duplicate allowed

        // Displaying elements using for-each loop
        for (String name : names) {
            System.out.println(name);
        }
    }
}
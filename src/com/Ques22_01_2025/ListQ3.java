package com.Ques22_01_2025;

import java.util.ArrayList;

public class ListQ3 {

	// Add an element at a specific index in an ArrayList.

	public static void main(String[] args) {

		// Creating an ArrayList
		ArrayList<String> names = new ArrayList<>();

		// Adding elements
		names.add("Durvesh");
		names.add("Sumedh");
		names.add("Swaraj");

		// Adding element at specific index (index 1)
		names.add(1, "Rahul");

		// Displaying the ArrayList
		for (String name : names) {
			System.out.println(name);
		}
	}
}

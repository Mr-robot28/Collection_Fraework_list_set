package com.Ques22_01_2025;

import java.util.ArrayList;
import java.util.List;

public class ListQ4 {

	public static void main(String[] args) {

		// Creating a List
		List<String> names = new ArrayList<>();

		// Adding elements
		names.add("Durvesh");
		names.add("Swaraj");
		names.add("Sumedh");
		names.add("Rahul");

		// Removing element at index 2
		names.remove(2);

		// Displaying the List after removal
		for (String name : names) {
			System.out.println(name);
		}
	}

}

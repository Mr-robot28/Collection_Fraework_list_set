package com.list_set;

import java.util.TreeSet;

public class SETQ8 {
	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<>();

		ts.add(5);
		ts.add(15);
		ts.add(25);

		System.out.println("Smallest: " + ts.first());
		System.out.println("Largest: " + ts.last());
	}
}
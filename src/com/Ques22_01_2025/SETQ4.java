package com.Ques22_01_2025;

import java.util.TreeSet;

public class SETQ4 {
	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<>();

		ts.add(30);
		ts.add(10);
		ts.add(20);
		ts.add(45);
		ts.add(36);
		System.out.println(ts.contains(10));
	}
}
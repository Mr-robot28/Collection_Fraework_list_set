package com.list_set;

import java.util.TreeSet;

public class SETQ9 {
	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<>();

		ts.add(2);
		ts.add(1);
		ts.add(3);

		for (int x : ts) {
			System.out.println(x);
		}
	}
}
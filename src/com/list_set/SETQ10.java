package com.list_set;

import java.util.ArrayList;
import java.util.TreeSet;

public class SETQ10 {
	public static void main(String[] args) {
		TreeSet<Integer> ts = new TreeSet<>();
		ts.add(10);
		ts.add(20);

		ArrayList<Integer> list = new ArrayList<>(ts);
		System.out.println(list);
	}
}
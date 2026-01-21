package com.list_set;

import java.util.LinkedHashSet;

public class SETQ5 {
	public static void main(String[] args) {
		int[] arr = { 10, 20, 10, 30, 20 };

		LinkedHashSet<Integer> lhs = new LinkedHashSet<>();

		for (int x : arr) {
			lhs.add(x);
		}

		System.out.println(lhs);
	}
}
package com.list_set;

import java.util.HashSet;

public class SETQ2 {
	public static void main(String[] args) {
		HashSet<Integer> hs = new HashSet<>();

		hs.add(10);
		hs.add(20);
		hs.add(10); 
		

		System.out.println(hs);

	}
}
package com.list_set;

import java.util.HashSet;

public class SETQ3 {
	public static void main(String[] args) {

		HashSet<String> hs = new HashSet<>();
		hs.add("Java");
		hs.add("Python");

		System.out.println(hs.contains("Java"));
	}
}
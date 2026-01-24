package com.Ques22_01_2025;

import java.util.HashMap;

public class MAPQ5 {
	public static void main(String[] args) {
		HashMap<Integer, String> mp = new HashMap<Integer, String>();
		mp.put(1, "Swaraj");
		mp.put(2, "Sumedh");
		mp.put(3, "Rahul");
		mp.put(4, "Durvesh");
		System.out.println(mp.containsValue("Swaraj"));
	}
}
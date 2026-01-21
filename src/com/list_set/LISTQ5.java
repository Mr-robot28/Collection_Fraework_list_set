package com.list_set;

import java.util.Vector;

public class LISTQ5 {
	public static void main(String[] args) {
//	5 Get last element in Vector 

		Vector<Integer> v1 = new Vector<Integer>();
		v1.add(25);
		v1.add(50);
		v1.add(55);
		v1.add(25);
		v1.add(58);
		v1.add(11);
		System.out.println(v1.lastElement());
	}
}
package com.list_set;

import java.util.Vector;

public class LISTQ6 {
	public static void main(String[] args) {
//		6 Removes element of the specified index
		
		Vector<String> v2 = new Vector<String>();
		v2.add("Car");
		v2.add("Bus");
		v2.add("Train");
		v2.add("Metro");
		v2.add("Flight");
		System.out.println(v2.remove(4));
	}
}
package com.list_set;

import java.util.LinkedList;

public class LISTQ9 {
public static void main(String[] args) {
//	9 Gets the Index num of the element
	
	LinkedList lu1 = new LinkedList();
	lu1.add(465);
	lu1.add("Yashraj");
	lu1.add(25.36);
	lu1.add(788554455655l);
	System.out.println(lu1.indexOf(25.36));
}
}
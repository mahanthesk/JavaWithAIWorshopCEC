package com.listinterface;

import java.util.ArrayList;
import java.util.List;

public class ListInterface1 {
	public static void main(String[] args) {
		
		//without generics
		List arr1 = new ArrayList();
		arr1.add(121); //int ---> Integer (auto boxing)
		// Integer ---> int (un-boxing)
//		arr1.add("Hello");
//		arr1.add(true);
//		arr1.add('M');
//		arr1.add(23.45);
		arr1.add(122);
		arr1.add(123);
		arr1.add(124);
		System.out.println(arr1);
		
//		int ele = arr1.get(2);
	}
}

package com.arrayinjava;

import java.util.Arrays;
import java.util.OptionalInt;
import java.util.Scanner;

public class Array2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of an Array: ");
		int size = sc.nextInt();
		int arr[] = new int[size]; // 10, 20, 30, 40
		
		for(int i=0;i<size;i++) {
			System.out.println("Enter "+(i+1)+" element: ");
			arr[i]=sc.nextInt();
		}
		OptionalInt max = Arrays.stream(arr).max();
		System.out.println(max.getAsInt());
		
		
		
		
//		int max = arr[0];
//		for(int ele: arr) {
//			if(ele>max) {
//				max=ele;
//			}
//		}
//		System.out.println("Max: "+max);
		
	}
}

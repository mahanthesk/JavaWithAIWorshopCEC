package com.looingstatements;

import java.util.Scanner;

public class LooingStatement3 {
	public static void main(String[] args) {
		// loop until user enter +ve value
		
		Scanner sc = new Scanner(System.in);
		int value = 0;
		do{
			System.out.println("Enter a number: ");
			 value = sc.nextInt();//-45
		}while(value<=0); //-45 <=0 --> true
		
		System.out.println("Your entered value: "+value);
		
	}
}

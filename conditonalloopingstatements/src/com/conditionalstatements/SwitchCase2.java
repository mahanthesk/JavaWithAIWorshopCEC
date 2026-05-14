package com.conditionalstatements;

import java.util.Scanner;

public class SwitchCase2 {
	public static void main(String[] args) {
		/*
		 * 1 --> mon
		 * 2 --> tue
		 * 3 --> wed
		 * 4 --> thu
		 * 5 --> fri
		 * 6 --> sat
		 * 7 --> sun
		 * ---- ----> invalid
		 */
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value: ");
		int userInput = sc.nextInt();
		
//		switch(userInput) {
//			case 1,2,3,4,5:{
//				System.out.println("WeekDay");
//				break;
//			}
//			case 6,7:{
//				System.out.println("Weekend");
//				break;
//			}
//			default:{
//				System.out.println("Invalid please try again!!!");
//			}
//		}
		
		switch(userInput) {
			case 1,2,3,4,5 ->System.out.println("WeekDay");
	
			case 6,7->System.out.println("Weekend");
			
			default->System.out.println("Invalid please try again!!!");
			
		}
		
	}
}

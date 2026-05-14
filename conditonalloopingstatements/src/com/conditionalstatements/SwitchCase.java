package com.conditionalstatements;

import java.util.Scanner;

public class SwitchCase {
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
		
		switch(userInput) {
			case 1:{
				System.out.println("Mon");
				break;
			}
			case 2:{
				System.out.println("Tue");
				break;
			}
			case 3:{
				System.out.println("Wed");
				break;
			}
			case 4:{
				System.out.println("Thu");
				break;
			}
			case 5:{
				System.out.println("Fri");
				break;
			}
			case 6:{
				System.out.println("Sat");
				break;
			}
			case 7:{
				System.out.println("Sun");
				break;
			}
			default:{
				System.out.println("Invalid please try again!!!");
			}
		}
		
	}
}

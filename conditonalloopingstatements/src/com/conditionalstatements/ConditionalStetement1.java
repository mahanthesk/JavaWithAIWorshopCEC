package com.conditionalstatements;

import java.util.Scanner;

public class ConditionalStetement1 {
	public static void main(String[] args) {
		/*
		 * if (true block), if else, else if, switch
		 * 
		 * Green --> go Red --> stop yellow --> ready ----- --> invalid
		 */

//		String str1 = "green";//string literal
////		String str2 = "green";
//		String str2 = new String("green");
//		System.out.println("1: "+(str1==str2)); //false
//		System.out.println("2: "+str1.equals(str2)); //true
//		System.out.println("3: "+str1.compareTo(str2));//0

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter value: ");
		String userInput = sc.next(); // green or Green or GReen

		if (userInput.equalsIgnoreCase("green")) {
			System.out.println("GO");
		}

		else if (userInput.equalsIgnoreCase("red")) {
			System.out.println("Stop");

		}

		else if (userInput.equalsIgnoreCase("Yellow")) {
			System.out.println("Ready");
		} else {
			System.out.println("Invalid");
		}

	}
}

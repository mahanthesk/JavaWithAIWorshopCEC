package com.looingstatements;

import java.util.Scanner;

public class LooingStatement2 {
	public static void main(String[] args) {
		// using while loop print number form 1 to user entered value
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt(); //1000
		
		int i = 1;
		while(i<=num) {
			System.out.print(i+" ");
			i++;
		}
		
	}
}

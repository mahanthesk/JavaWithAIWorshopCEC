package com.looingstatements;

import java.util.Scanner;

public class LooingStatement4 {
	public static void main(String[] args) {
		// using while loop print number form 1 to user entered value
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt(); //-45
		
		int i = 1;
		do{
			System.out.print(i+" ");
			i++; //2
		}while(i<=num); //2<=-45 --> false
		
	}
}

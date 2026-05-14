package com.looingstatements;

import java.util.Scanner;

public class LooingStatement5 {
	public static void main(String[] args) {
		// fizzbuzz
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		for(int i =1; i<=num;i++) {
			if(i%3==0 && i%5==0) {
				System.out.print("fizzbuzz ");
			}else if(i%3==0){
				System.out.print("fizz ");
			} else if (i%5 == 0) {
				System.out.print("buzz ");
			}else {
				System.out.print(i+ " ");
			} 
		}
		
	}
}

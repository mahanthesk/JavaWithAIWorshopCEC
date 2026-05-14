package com.looingstatements;

import java.util.Scanner;

public class LooingStatement6 {
	public static void main(String[] args) {
		// fizzbuzz

		int num = 10;
		
		for(int i =1; i<=num;i++) {
			if(i == 5) {
				continue;
			} else if(i==9) {
				break;
			}
			System.out.println(i+" ");
		}
		
	}
}

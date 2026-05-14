package com.userinput;

import java.security.DrbgParameters.NextBytes;
import java.util.Scanner;

public class UserInput {
	public static void main(String[] args) {
		// take student details name, usn, sec, marks, dep
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name: ");
		//1. next() 2. nextLine()
		String name = sc.nextLine();
		
		System.out.println("Enter your USN: ");
		int usn = sc.nextInt();
		
		System.out.println("Enter your section: ");
		char sec = sc.next().charAt(0); // B sec
		
		System.out.println("Enter your marks: ");
		float marks = sc.nextFloat();
		
		System.out.println("Enter your department: ");
		String dept = sc.next();
		
		System.out.println("Name: "+name);
		System.out.println("USN: "+usn);
		System.out.println("Section: "+sec);
		System.out.println("Marks: "+marks);
		System.out.println("Dept: "+dept);
		
	}
}

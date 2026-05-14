package com.finalkeyword;

final class Parent{
	public final void display() {
		System.out.println("parent method");
	}
}

class Child extends Parent{

	@Override
	public void display() {
		System.out.println("Child method");
	}
	
}


public class FinalKeyword {
	public static void main(String[] args) {
		//1. variable
		final double pi = 3.14;
		System.out.println("PI: "+pi);
//		pi = 3.45;
		final int marks;
		marks = 245;
		marks = 300;
		
	}
}

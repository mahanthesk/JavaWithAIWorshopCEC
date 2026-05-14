package com.classobject;

import java.util.Scanner;

class Student{
	//instance variable(belongs to object)
	String name;
	int roll;
	boolean isMale;
	
	//behaviour
	public void isWalking() {
		System.out.println("stduent is walking");
	}
	public static void isSleeping() { //static method
		System.out.println("stduent is Sleeping");
	}
}
public class ClassAndObject {
	public static void main(String[] args) {
		Student st1 = new Student();
		st1.name = "pavan";
		st1.roll = 12;
		st1.isMale = true;
		System.out.println(st1.name); //null
		System.out.println(st1.roll); //0
		System.out.println(st1.isMale);
		st1.isWalking();
		Student.isSleeping();
	}
}

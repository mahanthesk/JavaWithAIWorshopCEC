package com.accessmodifiers;

public class DefaultAccessModifier {
	public static void main(String[] args) {
		Person p = new Person();
		p.salary = 1000;
		System.out.println("Salary: "+p.salary);
//		p.age = 23; 
	}
}

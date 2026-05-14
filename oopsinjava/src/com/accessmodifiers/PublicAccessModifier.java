package com.accessmodifiers;

class Person{
	public String name;
	private int age;
	int salary;
}

public class PublicAccessModifier {
	public static void main(String[] args) {
		Person1 p = new Person1();
		p.name="pavan";
		System.out.println("Name: "+p.name);
//		p.age // we cann't access out side the class
	}
}

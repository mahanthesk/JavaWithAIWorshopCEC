package com.classobject;

import java.util.Scanner;

class Employee{
	String name;
	int salary;
	
	// parameterized constructor
	 Employee(String name, int salary) {
		this.name = name;
		this.salary = salary;
	}
	public void display() {
		System.out.println("Name: "+ name);
		System.out.println("Salary: "+ this.salary);
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + "]";
	}
	
}

public class ClassAndObject2 {
	public static void main(String[] args) {
		Employee emp1 = new Employee("darshan",12000);
//		emp1.display();
		System.out.println(emp1);
		Employee emp2 = new Employee("manoj",15000);
//		emp2.display();
		System.out.println(emp2);
	}
}

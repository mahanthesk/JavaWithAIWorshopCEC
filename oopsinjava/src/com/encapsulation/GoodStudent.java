package com.encapsulation;

class Student1{
	private String name;
	private int age;
	private String usn;
	@Override //dev1
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", usn=" + usn + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		if(name.isEmpty()) {
			System.out.println("error name should not be empty");
		}else {
			this.name = name;
		}
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getUsn() {
		return usn;
	}
	public void setUsn(String usn) {
		this.usn = usn;
	}
}


public class GoodStudent {
	public static void main(String[] args) {
		Student1 st1 = new Student1();
		st1.setName("");
		st1.setAge(21);
		st1.setUsn("1ch18cs034");
		
		System.out.println(st1.getName());
		
		System.out.println(st1);
	}
}

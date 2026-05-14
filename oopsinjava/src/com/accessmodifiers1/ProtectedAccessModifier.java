package com.accessmodifiers1;

import com.accessmodifiers.Person1;

public class ProtectedAccessModifier extends Person1{
	public static void main(String[] args) {
		ProtectedAccessModifier p1 = new ProtectedAccessModifier(); //child class of Person1 
		p1.display();
		
	}
}

package com.encapsulation;

class BankAccount1{
	private String accountHolderName;
	private int accountNumber;
	private int balance;
	
	public BankAccount1(String accountHolderName, int accountNumber, int balance) {
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	public void deposit(int amount) {
		if(amount <=0) {
			System.out.println("Amout should be greater than zero");
			return;
		}else {
			this.balance+=amount; //this.balance = this.balance+amount
		}
	}
	
	public int withDraw(int amount) {
		if(amount <=0 || amount>balance) {
			System.out.println("Invalid Amount");
			return 0;
		}else {
			this.balance-=amount; //this.balance = this.balance-amount
			return amount;
		}
	}
	public void printDetails() {
		System.out.println("Holder Name: "+this.accountHolderName);
		System.out.println("Account Number: "+this.accountNumber);
		System.out.println("Balance: "+ this.balance);

	}
}

public class GoodBackAccount {
	public static void main(String[] args) {
		BankAccount1 b1= new BankAccount1("pavan",1234,10000);
		b1.deposit(200); //10200
		int res = b1.withDraw(1000); //9200
		System.out.println("withDraw amount is: "+res);//1000
		b1.printDetails();//9200
	}
}

package com.abstraction;


class UPI implements PaymentMethod{

	@Override
	public void paymentType() {
		System.out.println("Payment Type is UPI");	
	}
	
}


class CreditCrad implements PaymentMethod{

	@Override
	public void paymentType() {
		System.out.println("Payment type is CreditCard");
	}
	
}

public class AbstractionUsingInterface {

}

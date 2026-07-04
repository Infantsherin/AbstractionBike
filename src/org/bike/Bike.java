package org.bike;

public interface Bike {
	
	void Cost();
	void speed();
	
	 default void emi() {
		System.out.println("EMI available");
		
		
	}
	default void amountPaid() {
		System.out.println("Amount paid");
	}

}

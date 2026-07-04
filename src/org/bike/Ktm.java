package org.bike;

public class Ktm implements Bike {

	@Override
	public void Cost() {
		System.out.println("Bike cost is 2 Lakhs");
		
	}

	@Override
	public void speed() {
		System.out.println("Bike speed is 180 km/h");
		
	}
	public static void main(String[] args) {
		Ktm k=new Ktm();
		k.Cost();
		k.speed();
		k.emi();
		k.amountPaid();
	}
	
	}

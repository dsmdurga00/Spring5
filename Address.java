package com.durga;

public class Address {

	private String housename;
	private int housenumber;
	private int pincode;
	
	public Address(String housename, int housenumber, int pincode) {
		
		this.housename  = housename;
		this.housenumber = housenumber;
		this.pincode = pincode;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return housename + " " + housenumber + " " + pincode;
	}

}

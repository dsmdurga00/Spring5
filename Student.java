package com.durga;

public class Student {
	
	private String name;
	private int rollno;
	private Address address;
	
	public Student(String name, int rollno, Address address) {
		
		this.name = name;
		this.rollno = rollno;
		this.address = address;
	}
	
	public void display() {
		
		System.out.println("Student Name is : " + name);
		System.out.println("Student Roll No. is : " + rollno);
		System.out.println("Student Address is : " + address);
		
//		System.out.println("Student Address is : " + address.getHousename() + " " + address.getHousenumber() + " " + address.getPincode());
	}

}

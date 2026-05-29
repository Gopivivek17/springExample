package com.cts.springexample.model;

public class Developer {
	
	private Computer computer; // computer is the reference of the interface 
//	Computer and IOC container will inject the object of Desktop.java or 
//	Laptop.java here cause these both class are implementing the interface Computer
	
	

//	public Developer(Computer computer) { // constructor injection
//		this.computer = computer;
//	}



	public Computer getComputer() {
		return computer;
	}



	public void setComputer(Computer computer) { // setter injection
		this.computer = computer;
	}



	public void build() {
		System.out.println("Working with Awesome project!");
		
		computer.Compile();
	}
	

	

	
}

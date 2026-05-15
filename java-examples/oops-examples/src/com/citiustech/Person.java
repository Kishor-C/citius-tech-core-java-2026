package com.citiustech;

public class Person {
	private String name;
	private long phone;
	public Person() { 
		name = "Guest";
		System.out.println("Person()");		
	}
	public Person(String name, long phone) {
		this.name = name;
		this.phone = phone;
		System.out.println("Person(String, long)");
	}
	// override toString
	@Override
	public String toString() {
		return "Name="+name+", Phone="+phone;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	
}

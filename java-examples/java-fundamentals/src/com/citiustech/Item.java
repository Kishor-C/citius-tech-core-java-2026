package com.citiustech;

public class Item {
	private int id; // id will not have setters
	private String name;
	private double price;
	public Item(int id, String name, double price) {
		this.id = id;
		this.name = name;
		this.price = price;
	}
	public int getId() {
		return id;
	}
	public String getName() { 
		return name;
	}
	public double getPrice() {
		return price;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setPrice(double price) {
		this.price = price;
	}	
	public void display() {
		System.out.println("Id = "+id+", Name = "+name+", Price = "+price);
	}
	public void applyDiscount(double discount) {
		double originalPrice = price;
		price = price - (price * discount);
		System.out.println("Discount applied!");
		System.out.println("Original price = "+originalPrice+", After discount price = "+price);
	}
}

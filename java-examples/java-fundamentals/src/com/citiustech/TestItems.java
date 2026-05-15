package com.citiustech;

public class TestItems {
	public static void main(String[] args) {
		Item item1 = new Item(250, "Bag", 5000); // [id=0, name=null, price=0.0]
		Item item2 = new Item(255, "Shoes", 2000); // [id=0, name=null, price=0.0]
		
		System.out.println("___________________________________________");
		item1.display();
		item2.display();
		System.out.println("___________________________________________");
		item1.display();
		item2.display();
		System.out.println("___________________________________________");
		item1.applyDiscount(0.1);
		item2.applyDiscount(0.15);
		System.out.println("___________________________________________");
		item1.display();
		item2.display();
	}
}

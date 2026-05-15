package com.citiustech;

public class TestPolymorphism {
	public static void main(String[] args) {
		Person person = new Person("Raj", 9999990000L);
		Doctor doctor = new Doctor(12345, "Anil", 9988776655L, "Dermitologist");
		printConsole(person);
		printConsole(doctor);
	}
	public static void printConsole(Object obj) { // HT = LT Object obj = new Doctor(12345, "Anil", 9988776655L, "Dermitologist");
		System.out.println(obj); // obj.toString()
	}
}

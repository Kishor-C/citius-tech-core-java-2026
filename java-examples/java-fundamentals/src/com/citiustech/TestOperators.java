package com.citiustech;

public class TestOperators {
	public static void main(String[] args) {
		int salary = 25000;
		int doubled = salary * 2;
		int doubledSalary = salary << 1;
		System.out.println("Doubled salary = "+doubled);
		System.out.println("Doubled salary = "+doubledSalary);
		
		int x = 2; // 0000 0000 0000 0000 0000 0000 0000 0010  
		int y = x << 1; // 0000 0000 0000 0000 0000 0000 0000 0100
		System.out.println("y = "+y);
		
		int z = -2 >> 1; // 1111 1111 1111 1111 1111 1111 1111 1111
		System.out.println("z = "+z);
		
		z = -3 >>> 2; // 0111 1111 1111 1111 1111 1111 1111 1111
		System.out.println("z = "+z);
	}
}

package com.examples;
/*
 * Functional interface will have only one abstract method
 */

interface Calculator {
	int calculate(int x, int y);
}

public class TestFunctionalInterface {
	public static void main(String[] args) {
		Calculator add = (a, b) -> a + b;
		Calculator sub = (a, b) -> a - b;
		Calculator multiply = (a, b) -> a * b;
		Calculator div = (a, b) -> a / b;
		printResult(add);
		printResult(sub);
		printResult(multiply);
		printResult(div);
		printResult((a, b) -> a * 2 * b); 
		
	}
	public static void printResult(Calculator calci) {
		int result = calci.calculate(20, 10);
		System.out.println(result);
	}
}

package com.examples;

import java.util.List;

public class TestStreams {
	public static void main(String[] args) {
		// Streams - it can process collection without modifying
		List<Integer> numbers = List.of(20, 30, 10, 40, 50, 60);
		System.out.println(numbers);
		// sorted(Comparator), forEach(Consumer)
		numbers.stream().sorted((x, y) -> y - x).forEach(x -> System.out.println(x));
		// Stream of price 
		List<Double> priceList = List.of(100.0, 200.0, 50.0, 75.0);
		System.out.println(priceList);
		// map(Function) - it takes Function as a parameter - transformation
		priceList.stream().map(x -> x * 1.05).forEach(x -> System.out.println(x));
		// reduce - it accepts stream of data and returns a single result
		// apply tax - 10% and find the total
		
		double total = priceList.stream().map(x -> x * 1.1).reduce(50.0, (a, b) -> a + b);
		System.out.println("Total = "+total);
		/*
		 * 100.0, 200.0, 50.0, 75.0
		 * init = 0.0, (0.0, 100.0) -> a = 0.0 + 100 
		 * init = 0.0, (100.0, 200.0) -> a = 300.0
		 * init = 0.0, (300.0, 50.0) -> a = 350.0
		 * 
		 */
		// filter(Predicate): it filters the element based on the condition
		System.out.println("Filtering >= 80");
		priceList.stream().filter(x -> x >= 80).forEach(x -> System.out.println(x));
		
	}
}

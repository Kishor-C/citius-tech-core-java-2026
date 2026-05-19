package com.examples;


import java.util.Set;
import java.util.TreeSet;
import java.util.function.Consumer;
import java.util.function.DoubleToIntFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class TestBuiltInFunctionalInterface {
	public static void main(String[] args) {
		/*
		 * Function, Comparator, Predicate, Supplier, Consumer
		 */
		Function<Integer, Integer> cube = input -> input * input * input;
		System.out.println("Cube of 2: "+cube.apply(2));
		System.out.println("*** Getting user name alone from multiple Users ****");
		User user1 = new User(100, "Raj", "raj@gmail.com");
		User user2 = new User(200, "Virat", "viratgmail.com");
		Function<User, String> names = input -> input.getName();
		System.out.println("Name: "+names.apply(user1));
		System.out.println("Name: "+names.apply(user2));
		// Predicate - used for applying conditions
		Predicate<User> predicateSize = input -> input.getName().length() > 4;
		System.out.println("Valid name: "+predicateSize.test(user1));
		System.out.println("Valid name: "+predicateSize.test(user2));
		// check if email has @
		Predicate<User> predicateEmail = input -> input.getEmail().contains("@");
		System.out.println("Valid email: "+predicateEmail.test(user1));
		System.out.println("Valid email: "+predicateEmail.test(user2));
		// use lambda expression for Comparator interface & pass it to to the TreeSet constructor
		// and then add User objects to the TreeSet
		Set<User> users = new TreeSet<User>((u1, u2) -> u1.getId() - u2.getId());
		users.add(user1);
		users.add(user2);
		users.add(new User(150, "Mohan", "mohan@gmail.com"));
		for(User u : users) {
			System.out.println(u);
		}
		/*
		 * Consumer - takes input and doesn't return any output - useful for logging, printing, sending emails
		 */
		System.out.println("_______________________________-");
		Consumer<User> consumer = (input) -> System.out.println(input);
		consumer.accept(user1);
		consumer.accept(user2);
		/*
		 * Supplier - doesn't take input but returns output - useful to generate OTPs or random numbers
		 */
		Supplier<String> supplier = () -> "ABC"+Double.valueOf(Math.random() * 1000);
		System.out.println(supplier.get());
	}
}

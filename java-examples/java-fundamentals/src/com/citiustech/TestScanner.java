package com.citiustech;

import java.util.Scanner;

public class TestScanner {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		/*
		 * next() - single word which is a String
		 * nextLine() - accepts text input until you hit enter
		 * nextDouble() - accepts double
		 * nextInt() - accepts int
		 * 
		 */
		System.out.println("Enter a name: ");
		String name = scan.next();
		System.out.println("Enter an age: ");
		int age = scan.nextInt();
		scan.nextLine();
		System.out.println("Enter a message");
		String message = scan.nextLine();
		System.out.println("Name="+name+", age="+age+", message="+message);
		scan.close(); 
	}
}

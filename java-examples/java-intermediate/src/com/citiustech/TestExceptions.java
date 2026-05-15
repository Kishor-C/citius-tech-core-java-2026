package com.citiustech;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TestExceptions {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter 2 inputs");
		try {
			int x = scan.nextInt();
			int y = scan.nextInt();
			int result = div(x, y);
			System.out.println("Main Result = "+result);
		} catch(RuntimeException e) { 
			System.out.println(e);
			System.out.println(e.getMessage());
		} finally {
			System.out.println("finally block");
		}
		scan.close();
		System.out.println("Program terminated normally");
	}
	public static int div(int x, int y) {
		int result = x / y;
		System.out.println("Div Result = "+result);
		return result;
	}
}

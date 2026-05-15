package com.citiustech;

import java.util.Scanner;

public class TestUsersArray {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter how many users you want to store");
		int size = scan.nextInt();
		// creating User array with the size
		User[] userItems = new User[size]; 
		for(int index = 0; index < userItems.length; index++) {
			System.out.println("Enter id, password and phone at the same time");
			userItems[index] = new User(scan.nextInt(), scan.next(), scan.nextLong());
			System.out.println("---------------------------------------------------------");
		}
		// using for each pass the user object to the printConsole
		for(User user : userItems) {
			TestUsers.printConsole(user);
		}
		scan.close();
	}
}

package com.citiustech;

public class TestUsers {
	public static void main(String[] args) {
		User user1 = new User(100, "Raj", 9929221133L);
		User user2 = new User(200, "Vijay", 8899223355L);
		User user3 = new User(300, "Ajay", 7766223355L);
		User user4 = new User(400, "Geetha", 9900223355L);
		User user5 = new User(500, "Preeti", 9911223355L);
		// store all these elements in an array
		User[] users = {user1, user2, user3, user4, user5};
		for(User u : users) {
			printConsole(u);
		}
	}
	// a method to print the user data
	public static void printConsole(User user) {
		System.out.println("Id = "+user.getId()+
				", Password = "+user.getPassword()+
				", Phone = "+user.getPhone());
	}
}

package com.citiustech;

public class TestString {
	public static void main(String[] args) {
		String email = "alex@gmail.com";
		String upperCase = email.toUpperCase();
		System.out.println("Email = "+email);
		System.out.println("UpperCase = "+upperCase);
		char code = email.charAt(6);
		System.out.println("At 6th index, character = "+code);
		String username = email.substring(0, email.indexOf("@"));
		System.out.println("Name = "+username);
		System.out.println("Length of email: "+email.length());
		boolean isPresent = email.contains("@");
		System.out.println("Is Present: "+isPresent);
		// extract the domain name from the email and print it
		String domain = email.substring(email.indexOf("@") + 1, email.lastIndexOf("."));
		System.out.println("Domain = "+domain);
		System.out.println("Is Email empty: "+email.isBlank());
		String emailIDs = "kishor@gmail.com; alex@gmail.com; ravi@gmail.com";
		String[] ids = emailIDs.split(";"); 
		for(String id : ids) {
			System.out.println(id.strip());
		}
	}
}

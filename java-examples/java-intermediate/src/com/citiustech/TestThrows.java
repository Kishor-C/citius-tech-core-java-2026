package com.citiustech;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.SQLException;

class InvalidPinException extends Exception {
	InvalidPinException() {
		super();
	}
	InvalidPinException(String msg) {
		super(msg);
	}
}

public class TestThrows {
	public static void main(String[] args) {
		try {
			double amount = getBalance(12345);
			System.out.println("Balance = "+amount);
		} catch(InvalidPinException e) {
			System.err.println(e.getMessage());
		}
	}	
	public static double getBalance(long accountNo) throws InvalidPinException {
		try {
			// real logic - writing SQL statement to get the balance that throws CheckedException 
			FileInputStream fis = new FileInputStream("message3.txt");
			fis.close();
		} catch(IOException e) {
			e.printStackTrace();
			throw new InvalidPinException("*********Incorrect PIN*************");
		}
		return 100;
	}
}

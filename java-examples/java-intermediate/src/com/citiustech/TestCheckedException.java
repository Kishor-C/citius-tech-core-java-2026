package com.citiustech;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class TestCheckedException {
	public static void main(String[] args) {
		try {
			// below line throws FileNotFoundException
			FileInputStream fileInput = new FileInputStream("message.txt");
			// below line throws IOException
			fileInput.close();
		}
		catch(FileNotFoundException e) {
			System.out.println("FNFE catch");
			System.out.println(e);
		} 
		catch(IOException e) {
			System.out.println("IOE catch");
			System.out.println(e);
		} 
		
		// below code generates unchecked exception - ArithmeticException
		//int result = 20/0;
		//System.out.println("Result = "+result);
		System.out.println("Main ends normally");
	}
}

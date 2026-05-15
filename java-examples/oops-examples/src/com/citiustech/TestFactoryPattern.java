package com.citiustech;

public class TestFactoryPattern {
	public static void main(String[] args) {
		// 10 - developers
		DBDriver driver = FactoryPatternDriver.getDBDriverInstance();
		driver.getConnection();
	}
}

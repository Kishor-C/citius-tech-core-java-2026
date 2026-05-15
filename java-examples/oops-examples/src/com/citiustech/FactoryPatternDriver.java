package com.citiustech;

public class FactoryPatternDriver {
	public static DBDriver getDBDriverInstance() { 
		MySQLDriver driver = new MySQLDriver();
		return driver;
	}
}

/*
	1 to 10
	// directly creating the object
	MySQLDriver driver = new MySQLDriver();
	
	// abstraction
	DBDriver driver = FactoryPatternDriver.getDBDriverInstance();

*/
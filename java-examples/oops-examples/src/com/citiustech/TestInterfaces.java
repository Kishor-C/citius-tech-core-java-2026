package com.citiustech;

interface DBDriver { 
	void getConnection();
	void executeQuery();
}
class MySQLDriver implements DBDriver {
	@Override
	public void getConnection() {
		System.out.println("connecting to mysql");
	}
	@Override
	public void executeQuery() {
		System.out.println("query to mysql");
	} 
}
class OracleDriver implements DBDriver {
	@Override
	public void getConnection() {
		System.out.println("connecting to oracle");
	}
	@Override
	public void executeQuery() {
		System.out.println("query to oracle");
	} 
}
class PostgreSQL implements DBDriver {
	@Override
	public void getConnection() {
		System.out.println("connecting to postgresql");
	}
	@Override
	public void executeQuery() {
		System.out.println("query to postgresql");
	} 
}
abstract class AbstractDriver implements DBDriver {
	@Override
	public void getConnection() {
		System.out.println("connecting to abstract db");
	}
}
class MyDBLite extends AbstractDriver {
	@Override
	public void executeQuery() {
		System.out.println("query to abstract lite db");
	} 
}
class MyDBPro extends AbstractDriver {
	@Override
	public void executeQuery() {
		System.out.println("query to pro db");
	} 
}
public class TestInterfaces {
	public static void main(String[] args) {
		// CITIUS Tech uses MySQL
		MySQLDriver mysql = new MySQLDriver();
		dbRepository(mysql);
		// Amazon uses Oracle
		OracleDriver oracle = new OracleDriver();
		dbRepository(oracle);
		// wellsfargo
		PostgreSQL postgres = new PostgreSQL();
		dbRepository(postgres);
		// flipkart - lite
		MyDBLite mydbLite = new MyDBLite();
		dbRepository(mydbLite);
		// flipkart - pro
		MyDBPro mydbPro = new MyDBPro();
		dbRepository(mydbPro);
		
	}
	// client code that works for all the implementations
	public static void dbRepository(DBDriver driver) {
		driver.getConnection();
		driver.executeQuery();
		System.out.println("______________________________________");
	}
}

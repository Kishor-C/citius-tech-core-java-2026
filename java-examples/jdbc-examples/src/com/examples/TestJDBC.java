package com.examples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class TestJDBC {
	public static void main(String[] args) {
		try {
			// 1. Load the driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			// 2. Establish the DB Connection
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/citius_db", "root", "root");
			System.out.println("Verify connection: "+conn);
			// 3. Create Statements
			PreparedStatement statement1 = conn.prepareStatement("insert into employee(name, salary) values(?,?)");
			statement1.setString(1, "Charles");
			statement1.setDouble(2, 75000.0);
			
			//3.1 Create Select Statement
			PreparedStatement statement2 = conn.prepareStatement("select id, name, salary from employee");
			
			// 4. Execute Insert Statements
			statement1.executeUpdate();
			// 4.1 Execute Select Statements
			ResultSet result = statement2.executeQuery();
			while(result.next()) {
				System.out.println("Id = "+result.getInt("id"));
				System.out.println("Name = "+result.getString("name"));
				System.out.println("Salary = "+result.getDouble("salary"));
				System.out.println("________________________________________");
			}
			// 5. Closing the Resources
			result.close();
			statement1.close();
			statement2.close();
			conn.close();
			System.out.println("JDBC is working fine....");
		} catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
}

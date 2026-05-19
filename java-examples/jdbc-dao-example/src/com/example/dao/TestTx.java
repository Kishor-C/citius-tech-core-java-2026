package com.example.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class TestTx {

	public static void main(String[] args) {
		try {
			Connection connection = DBUtil.getConnection();
			connection.setAutoCommit(false);
			PreparedStatement statement = connection.prepareStatement("insert into employee(name, salary) values (?,?)");
			int insertedRows = 0;
			Scanner scanner = new Scanner(System.in);
			System.out.println("Insert 5 records by entering name & salary");
			for(int i = 1; i <= 5; i++) {
				System.out.println("Inserting Record: "+i);
				System.out.println("Enter name");
				statement.setString(1, scanner.next());
				System.out.println("Enter salary");
				statement.setDouble(2, scanner.nextDouble());
				insertedRows = statement.executeUpdate() + insertedRows;
				System.out.println("Inserted rows = "+insertedRows);
				if(i == 3) {
					connection.rollback();
				}
			}
			connection.commit();
			statement.close();
			connection.close();
			scanner.close();
		} catch(ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
	}

}

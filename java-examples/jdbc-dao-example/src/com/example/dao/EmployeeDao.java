package com.example.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.beans.Employee;

public class EmployeeDao {
	/*
	 * This class will have insert, update, delete, retreieve logics
	 */
	public int save(Employee employee) {
		int status = 0;
		try {
			Connection connection = DBUtil.getConnection();
			PreparedStatement statement = 
					connection.prepareStatement("insert into employee(name, salary) values(?,?)", 
							Statement.RETURN_GENERATED_KEYS);
			//CallableStatement statement = connection.prepareCall("{call insert_employee(?,?)}");
			statement.setString(1, employee.getName());
			statement.setDouble(2, employee.getSalary());
			status = statement.executeUpdate(); // executeUpdate returns number of rows affected
			// PreparedStatement knows the primary key, it is a result of single column having primary key
			ResultSet result = statement.getGeneratedKeys();
			if(result.next()) {
				status = result.getInt(1); // 1st column value is returned
			}
			statement.close();
			connection.close();
			
		} catch(SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			// we must re-throw custom exception for the client
		}
		return status;
	}
	// delete employee based on id
	public int deleteById(int id) {
		// if status is 1 then record is deleted
		int status = 0;
		try {
			Connection connection = DBUtil.getConnection();
			PreparedStatement statement = connection.prepareStatement("delete from employee where id = ?");
			statement.setInt(1, id);
			status = statement.executeUpdate(); // executeUpdate returns number of rows affected
			statement.close();
			connection.close();
		} catch(SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			// we must re-throw custom exception for the client
		}
		return status;
	}
	// update salary using id
	public int update(int id, double salary) {
		int status = 0;
		try {
			Connection connection = DBUtil.getConnection();
			PreparedStatement statement = connection.prepareStatement("update employee set salary = ? where id = ?");
			statement.setDouble(1, salary);
			statement.setInt(2, id);
			status = statement.executeUpdate(); // executeUpdate returns number of rows affected
			statement.close();
			connection.close();
			
		} catch(SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			// we must re-throw custom exception for the client
		}
		return status;
	}
	// method to find all the records
	public List<Employee> findAll() {
		try {
			Connection connection = DBUtil.getConnection();		
			PreparedStatement statement = connection.prepareStatement("select * from employee");
			ResultSet result = statement.executeQuery();
			List<Employee> list = new ArrayList<>();
			while(result.next()) {
				Employee employee = new Employee(result.getInt("id"), result.getString("name"), result.getDouble("salary"));
				list.add(employee);
			}
			result.close();
			statement.close();
			connection.close();
			return list;
		} catch(SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			// in real time you throw custom exception
			return null;
		}
	}
	
	// method to find by id
	public Employee findById(int id) {
		try {
			Connection connection = DBUtil.getConnection();		
			PreparedStatement statement = connection.prepareStatement("select * from employee where id = ?");
			statement.setInt(1, id);
			ResultSet result = statement.executeQuery();
			Employee employee = null;
			if(result.next()) {
				employee = new Employee(result.getInt("id"), result.getString("name"), result.getDouble("salary"));
			} 
			result.close();
			statement.close();
			connection.close();
			return employee;
		} catch(SQLException | ClassNotFoundException e) {
			e.printStackTrace();
			// in real time you throw custom exception
			return null;
		}
	}
}

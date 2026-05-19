package com.example.ui;

import java.util.Scanner;

import com.example.beans.Employee;
import com.example.dao.EmployeeDao;

public class TestUI {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		EmployeeDao dao = new EmployeeDao();
		int choice = 0;
		do {
			System.out.println("1: Save 2: Find By Id 3: Find All 4: Update Salary 5: Delete By Id 6: Exit");
			choice = scan.nextInt();
			switch(choice) {
			case 1: {
				System.out.println("Enter name");
				String name = scan.next();
				System.out.println("Enter salary");
				double salary = scan.nextDouble();
				Employee employee = new Employee(name, salary);
				int status = dao.save(employee);
				if(status > 0) System.out.println("Employee saved");
				else System.err.println("Employee not saved");
				break;
			}
			case 2: {
				System.out.println("Enter id");
				int id = scan.nextInt();
				Employee employee = dao.findById(id);
				if(employee != null)	System.out.println(employee);
				else System.err.println("Employee not found");
				break;
			}
			case 3: {
				break;
			}
			}
		} while(choice != 6);
		scan.close();
	}
}

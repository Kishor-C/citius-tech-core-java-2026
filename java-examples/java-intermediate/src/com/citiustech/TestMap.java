package com.citiustech;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TestMap {
	public static void main(String[] args) {
		// key is Integer, value is Employee type
		Map<Integer, Employee> map;
		map = new HashMap<Integer, Employee>();
		map.put(100, new Employee(100, "Raj1", 35000));
		map.put(200, new Employee(200, "Raj2", 25000));
		map.put(300, new Employee(300, "Raj3", 45000));
		// to retrieve you can use key
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter id to retrieve");
		int id = scan.nextInt();
		Employee emp = map.get(id);
		System.out.println(emp);
		// to modify you can use setter method of value type
		System.out.println("Enter id and salary to modify");
		id = scan.nextInt();
		double salary = scan.nextDouble();
		emp = map.get(id);
		if(emp != null) {
			emp.setSalary(salary);
			System.out.println("_____ salary is modified _____");
			System.out.println(emp);
		}
		// remove the employee having id 300
		map.remove(300);
		System.out.println("Employee is removed");
		System.out.println(map);
		// replace enter value of a map
		map.replace(100, new Employee(100, "Rajesh", 40000));
		System.out.println("___ after replacing ____");
		System.out.println(map);
		scan.close();
	}
}

package com.citiustech;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;
import java.util.Set;

public class TestEmployeeSet {
	public static void main(String[] args) {
		Set<Employee> employees = new HashSet<Employee>();
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter number of employees you want to add");
		int size = scan.nextInt();
		// loop to add - try to add the duplicate employee in a Set
		for(int i = 0; i < size; i++) {
			System.out.println("Enter id, name and salary");
			Employee employee = new Employee(scan.nextInt(), scan.next(), scan.nextDouble());
			employees.add(employee);
			System.out.println("added: "+(i + 1));
		}
		// loop to display
		Iterator<Employee> iterate = employees.iterator();
		while(iterate.hasNext()) {
			Employee item = iterate.next();
			System.out.println(item);
		}
		scan.close();
	}
}

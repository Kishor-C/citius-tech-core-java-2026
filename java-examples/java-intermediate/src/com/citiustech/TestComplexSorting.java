package com.citiustech;

import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

class SortByNameInAsc implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		if(o1.getName().equals(o2.getName())) {
			return o1.getId() - o2.getId();
		}
		return o1.getName().compareTo(o2.getName());
	}
}
// create sorting class to sort id, name, salary in both ascending & descending
// test all the sorting technique for same data
// Note: when you subtract double you get double, hence use Double.compare(x, y)
public class TestComplexSorting {
	public static void main(String[] args) {
		Set<Employee> tree = new TreeSet<Employee>(new SortByNameInAsc());
		tree.add(new Employee(200, "Alex1", 50000));
		tree.add(new Employee(500, "Alex3", 20000));
		tree.add(new Employee(300, "Alex4", 30000));
		tree.add(new Employee(400, "Alex3", 10000));
		tree.add(new Employee(100, "Alex5", 70000));
		tree.add(new Employee(600, "Alex7", 90000));
		tree.add(new Employee(700, "Alex6", 60000));
		for(Employee emp: tree) {
			System.out.println(emp);
		}
		
	}
}

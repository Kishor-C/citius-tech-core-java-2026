package com.citiustech;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class TestSimpleSorting {
	public static void main(String[] args) {
		Set<Integer> tree = new TreeSet<Integer>();
		tree.add(2);
		tree.add(3);
		tree.add(6);
		tree.add(5);
		tree.add(1);
		tree.add(4);
		System.out.println(tree);
		Map<Integer, String> user = new TreeMap<Integer, String>();
		user.put(300, "Raj");
		user.put(500, "Vijay");
		user.put(100, "Manu");
		user.put(200, "Pavan");
		System.out.println(user);
		/*
		 * Create another java class TestComplexSorting and
		 * add some employee objects to the TreeSet and print the TreeSet
		 */
	}
}

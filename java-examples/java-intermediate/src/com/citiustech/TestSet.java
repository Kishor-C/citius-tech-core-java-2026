package com.citiustech;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TestSet {
	public static void main(String[] args) {
		Set<Integer> set = new HashSet<Integer>();
		set = new LinkedHashSet<Integer>();
		set = new TreeSet<Integer>();
		set.add(25);
		set.add(35);
		set.add(15);
		set.add(5);
		set.add(55);
		set.add(45);
		set.add(45);
		// remove the element
		set.remove(15);
		// print all the elements
		System.out.println(set);
		// size of the collection
		System.out.println("Size = "+set.size());
		// iterate elements one by one - Iterator - hasNext, next, remove
		Iterator<Integer> iterate = set.iterator();
		while(iterate.hasNext()) {
			int item = iterate.next();
			if(item > 40) {
				iterate.remove();
			}
		}
		System.out.println(set);
	}
}

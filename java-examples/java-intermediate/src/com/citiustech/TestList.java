package com.citiustech;

import java.util.ArrayList;
import java.util.List;

public class TestList {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<Integer>();
		list.add(20);
		list.add(10);
		list.add(30);
		list.remove(Integer.valueOf(10));
		list.add(1, 200);
		System.out.println(list);
	}
}

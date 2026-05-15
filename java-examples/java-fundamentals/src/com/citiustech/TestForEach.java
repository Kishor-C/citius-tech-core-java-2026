package com.citiustech;

public class TestForEach {
	public static void main(String[] args) {
		int[] marks = {67, 88, 90, 66, 95};
		for(int index = 0; index < marks.length; index++) {
			System.out.println("Marks = "+marks[index]);
		}
		System.out.println("____________________________________");
		for(int item : marks) {
			System.out.println("Marks = "+item);
		}
		/*
		 * Using strings 
		 */
		System.out.println("____________________________________");
		String[] teams = {"RCB", "MI", "CSK", "KKR"};
		for(String item : teams) {
			System.out.println("Team = "+item);
		}
	}
}

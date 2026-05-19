package com.examples;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class TestDateAndTime {
	public static void main(String[] args) {
		/*
		 * LocalDate, LocalTime, LocalDateTime - ISO
		 */
		LocalDate today = LocalDate.now();
		LocalDate joining = LocalDate.parse("2024-01-19");
		System.out.println("Today: "+today+", Joining Date: "+joining);
		int experienceInDays = Period.between(joining, today).getDays();
		System.out.println("Experience in days: "+experienceInDays);
		int experienceInYears = Period.between(joining, today).getYears();
		System.out.println("Experience in years: "+experienceInYears);
		
		LocalTime currentTime = LocalTime.now();
		System.out.println("Current Time: "+currentTime);
	}
}

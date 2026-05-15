package com.citiustech.common;

public class Account {
	// package scope - visible within the package
	void calculateInterest() {
		System.out.println("calculateInterest() inside Account");
	}
	protected void applyInterest() {
		System.out.println("applyInterest() inside common.Account");
	}
}

package com.citiustech.customer;

import com.citiustech.common.Account;

public class SavingsAccount extends Account {
	public void charges() {
		applyInterest();
		System.out.println("charges() inside common.SavingsAccount");
	}
}

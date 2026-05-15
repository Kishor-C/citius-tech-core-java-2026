package com.citiustech;

class TicketCounter { 
	public static int counter = 0;
	public static final int seats = 100;
}

public class TestKeywords {
	public static void main(String[] args) {
		TicketCounter counter1 = new TicketCounter();
		TicketCounter counter2 = new TicketCounter();
		counter1.counter = 10; // -> TicketCounter.counter = 10
		System.out.println("Counter2 = "+counter2.counter);
		System.out.println("Counter = "+TicketCounter.counter);
		
		
	}
}

package com.example.unittest;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.Calculator;

public class TestJunit {
	/*
	 * Inside the @Test method you write asserts
	 * asserts check expected & actual result
	 */
	Calculator calci;
	@Test
	public void testFeature() {
		System.out.println("testFeature()");
	}
	@Test
	public void testAnotherFeature() {
		System.out.println("testAnotherFeature()");
	}
	@Test
	public void testMod() {
		int result = calci.mod(20, 10);
		//assertEquals compares expected and actual result
		Assertions.assertEquals(0, result);
	}
	@BeforeEach
	public void before() {
		calci = new Calculator();
	}
	@AfterEach
	public void after() {
		calci=null;
	}
}

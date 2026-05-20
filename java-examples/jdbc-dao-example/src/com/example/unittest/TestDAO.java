package com.example.unittest;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.beans.Employee;
import com.example.dao.EmployeeDao;

public class TestDAO {

	private EmployeeDao dao;
	@BeforeEach
	public void init() {
		dao = new EmployeeDao();
	}
	@AfterEach
	public void destroy() {
		dao = null;
	}
	@Test
	public void testInsertDelete() {
		int key = dao.save(new Employee("Test", 5000));
		System.out.println("key generated: "+key);
		Assertions.assertTrue(key > 0);
		int deleteStatus = dao.deleteById(key);
		Assertions.assertTrue(deleteStatus == 1);
	}
	@Test
	public void testDeleteByWrongId() {
		int result = dao.deleteById(-1);
		Assertions.assertTrue(result == 0);
	}
	@Test
	public void testFindAll() {
		List<Employee> list = dao.findAll();
		Assertions.assertTrue(list.size() > 0);
	}
	
}

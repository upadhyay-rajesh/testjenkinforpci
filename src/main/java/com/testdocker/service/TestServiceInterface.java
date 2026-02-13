package com.testdocker.service;

import java.util.List;

import com.testdocker.entity.Employee;



public interface TestServiceInterface {

	List<Employee> getAll();

	String createProfileService(com.testdocker.entity.Employee ee);

}

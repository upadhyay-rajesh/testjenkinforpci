package com.testdocker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.testdocker.dao.TestDAOInterface;
import com.testdocker.entity.Employee;

@Service
@Transactional
public class TestService implements TestServiceInterface {
	
	@Autowired
	private TestDAOInterface dao;
	

	@Override
	public List<Employee> getAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public String createProfileService(Employee ee) {
		dao.save(ee);
		return "profile created";
	}

}

package com.testdocker.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.testdocker.entity.Employee;

@Repository
public interface TestDAOInterface extends JpaRepository<Employee, String>{

}

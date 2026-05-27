package com.msedcl.main.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.msedcl.main.entity.Employee;


public interface EmployeeRepository 
{
	
	//select Employee by Id 
	Employee getEmployeeByEmployeeId(int employeeId);
	
	//Add new Employee 
	Employee addNewEmployee(Employee employee);
	
	//Update Existing Employee 
	Employee updateEmployee(Employee employee);

	//Delete Existing Employee 
	boolean deleteEmployeeByEmployeeId(int employeeId);
	
	//List of all Employees
	List<Employee> getAllEmployeeList();
	
	//List of all Employees search by Name
	List<Employee> getAllEmployeeListByName(String name);
	

	//List of all Employees search by Name
	long getCountOfEmployees();
	
	//List of all Employees search by Name
	double getMaxSalaryofEmployee();
	
}

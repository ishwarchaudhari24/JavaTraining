package com.msedcl.main.service;

import java.util.List;

import com.msedcl.main.entity.Employee;

public interface EmployeeService 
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

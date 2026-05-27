package com.msedcl.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.msedcl.main.entity.Employee;
import com.msedcl.main.repository.EmployeeRepository;
import com.msedcl.main.repository.EmployeeRepositoryImpl;

@Service
public class EmployeeServiceImpl implements EmployeeService
{
	private EmployeeRepository employeeRepository;
	
	

	public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
		super();
		this.employeeRepository = employeeRepository;
	}

	@Override
	public Employee getEmployeeByEmployeeId(int employeeId) 
	{
		return employeeRepository.getEmployeeByEmployeeId(employeeId);
	}

	@Override
	public Employee addNewEmployee(Employee employee) 
	{
		return employeeRepository.addNewEmployee(employee);
	}

	@Override
	public Employee updateEmployee(Employee employee) 
	{
		return employeeRepository.updateEmployee(employee);
	}

	@Override
	public boolean deleteEmployeeByEmployeeId(int employeeId) 
	{
		return employeeRepository.deleteEmployeeByEmployeeId(employeeId);
	}

	@Override
	public List<Employee> getAllEmployeeList() 
	{
		return employeeRepository.getAllEmployeeList();
	}

	@Override
	public List<Employee> getAllEmployeeListByName(String name) 
	{
		return employeeRepository.getAllEmployeeListByName(name);
	}

	@Override
	public long getCountOfEmployees() {
		return employeeRepository.getCountOfEmployees();
	}

	@Override
	public double getMaxSalaryofEmployee() {
		return employeeRepository.getMaxSalaryofEmployee();
	}

}

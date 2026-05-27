package com.msedcl.main.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.msedcl.main.entity.Employee;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository 
{	
	//@Autowired  //Instead of this parameterised constructor is called.  
	private JdbcTemplate jdbcTemplate;
	
	private static final String ADD_NEW_EMPLOYEE_SQL = "INSERT INTO employee_details(employee_name,salary) values(?,?)";
	private static final String UPDATE_EXISTING_EMPLOYEE_SQL = "UPDATE employee_details set employee_name = ?, salary = ? WHERE employee_id = ?";
	private static final String DELETE_EXISTING_EMPLOYEE_SQL = "DELETE FROM employee_details WHERE employee_id = ?";
	
	private static final String SELECT_EMPLOYEE_BY_EMPLOYEE_ID_SQL = "SELECT * FROM employee_details WHERE employee_id = ?";
	private static final String SELECT_ALL_EMPLOYEE_SQL = "SELECT * FROM employee_details";
	
	
	public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate) 
	{
		super();
		System.out.println("EmployeeRepositoryImpl : Parametrised Consructor EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate)  is Called. ");
		this.jdbcTemplate = jdbcTemplate;
	}
	

	public Employee getEmployeeByEmployeeId(int employeeId) 
	{
		return jdbcTemplate.queryForObject
				(
						SELECT_EMPLOYEE_BY_EMPLOYEE_ID_SQL, 
						(rs, rowCount) -> new Employee 
							(
								rs.getInt(1),
								rs.getString(2),
								rs.getDouble(3)
							),employeeId 
				);
	}

	@Override
	@Transactional
	public Employee addNewEmployee(Employee employee)	
	{
		int rowsInserted = jdbcTemplate.update( ADD_NEW_EMPLOYEE_SQL, employee.getName(), employee.getSalary() );
		
		if( rowsInserted > 0 )
		{
			System.out.println("EmployeeRepositoryImpl : addNewEmployee() ::  rowsInserted : "+rowsInserted);
			return employee;
		}
		else
			return null;
		
	}

	@Override
	public Employee updateEmployee(Employee employee) 
	{
		int rowsUpdated = jdbcTemplate.update( UPDATE_EXISTING_EMPLOYEE_SQL, employee.getName(), employee.getSalary() , employee.getEmployeeId() );
		if( rowsUpdated > 0 )
		{
			System.out.println("EmployeeRepositoryImpl : updateEmployee() ::  rowsUpdated : "+rowsUpdated);
			return employee;
		}
		else
			return null;
	}

	@Override
	public boolean deleteEmployeeByEmployeeId(int employeeId) 
	{				
		int rowsDeleted = jdbcTemplate.update( DELETE_EXISTING_EMPLOYEE_SQL, employeeId );
		if( rowsDeleted > 0 )
		{
			System.out.println("EmployeeRepositoryImpl : deleteEmployeeByEmployeeId() ::  rowsDeleted : "+rowsDeleted);
			return true;
		}
		else
			return false;		
		
	}

	@Override
	public List<Employee> getAllEmployeeList() 
	{	
//		RowMapper<Employee> employeeRowMapper = (rs, row) -> 
//		new Employee(
//				rs.getInt(1), 
//				rs.getString(2), 
//				rs.getDouble(3));
//		
//		
//		return jdbcTemplate.query(SELECT_ALL_EMPLOYEE, employeeRowMapper);
		
		return jdbcTemplate.query
				(
						SELECT_ALL_EMPLOYEE_SQL, 
						(rs, rowCount) -> new Employee 
							(
								rs.getInt(1),
								rs.getString(2),
								rs.getDouble(3)
							)
				);
	}

	@Override
	public List<Employee> getAllEmployeeListByName(String name) 
	{
		
		
		return null;
	}

	@Override
	public long getCountOfEmployees() 
	{
		long count = 0;
		
		
		return count;
	}

	@Override
	public double getMaxSalaryofEmployee() 
	{
		
		return 0;
	}

}




package com.msedcl.main;


import java.util.Arrays;
import java.util.List;

import com.msedcl.main.entity.Department;
import com.msedcl.main.entity.Employee;
import com.msedcl.main.util.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class OneToManyMain {

	public static void main(String[] args) 
	{
		///select();
		///insert();
	}
	/**
	 * Works with Department One To One
	public static void select() 
	{
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		Department existingDepartment = entityManager.find(Department.class, 1);
		
		entityManager.close();
		
		System.out.println("existingDepartment : "+existingDepartment.getDepartmentName());
		
		List<Employee> employeeList = existingDepartment.getEmployeeList();
		
		employeeList.forEach( e -> System.out.println(e) );				
	}
	
	public static void insert() 
	{
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		entityTransaction.begin();
		
		Employee employee1 = new Employee(0,"ISHWAR4", 190000);
		Employee employee2 = new Employee(0,"Pankaj4", 190000);
		
		List<Employee> listOfEmployee = Arrays.asList(employee1, employee2);
		
		Department department = new Department(0,"Sales NEW1", listOfEmployee);
		
		entityManager.merge(department);
		
		entityTransaction.commit();
		
		entityManager.close();								
	}
	*/

}

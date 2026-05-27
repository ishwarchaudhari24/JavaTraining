package com.msedcl.main;

import com.msedcl.main.entity.Department;
import com.msedcl.main.entity.Employee;
import com.msedcl.main.util.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class ManyToOneMain {

	public static void main(String[] args)
	{
		select();
		insert();
	}
	
	public static void select()
	{
		EntityManager entityManager = HibernateUtil.getEntityManager();
		Employee existingEmployee = entityManager.find(Employee.class, 1);
		entityManager.close();
		System.out.println(existingEmployee);
	}
	
	public static void insert()
	{
		EntityManager entityManager = HibernateUtil.getEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		entityTransaction.begin();
		
		/*
		//Cascade - persist is required.
		Employee employee = new Employee(0,"TEST", 15000, new Department(0,"Sales") );		
		entityManager.persist(employee);
		*/
		
		/*
		//Cascade - MERGE is required.
		Employee employeeNew = new Employee(0,"REEMA", 15000, new Department(1,"IT") );				
		entityManager.merge(employeeNew);
		*/
		
		Employee employeeNew = new Employee(0,"REEMA 1", 15000, new Department(1,"IT") );				
		entityManager.persist(employeeNew);
		
				
		entityTransaction.commit();
		entityManager.close();
		
		System.out.println(employeeNew);
	}


}

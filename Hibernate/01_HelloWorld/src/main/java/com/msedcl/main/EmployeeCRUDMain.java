package com.msedcl.main;

import java.util.Scanner;

import com.msedcl.main.entity.Employee;
import com.msedcl.main.util.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EmployeeCRUDMain {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int employeeId, choice;
		String name, continueChoice;
		double salary;

		do 
		{
			System.out.println("Menu");
			System.out.println("1. Add New Employee");
			System.out.println("2. Find Employee by Employee ID");
			System.out.println("3. Delete Employee by Employee ID");
			System.out.println("4. Update Employee by Employee ID");
			System.out.println("5. Merge and Update Employee by Employee ID");
			System.out.println("Enter your choice");
			choice = scanner.nextInt();
			switch (choice) 
			{
				case 1:
					System.out.println("Enter Name");
					name = scanner.next();
					System.out.println("Enter Salary");
					salary = scanner.nextDouble();
					Employee employee = new Employee(0, name, salary);
					addNewEmployee(employee);
					break;
					
				case 2:
					System.out.println("Enter Employee Id");
					employeeId = scanner.nextInt();								
					getEmployeeByEmployeeId( employeeId );
					break;
	

				case 3:
					System.out.println("Enter Employee Id to Delete Employee ");
					employeeId = scanner.nextInt();								
					deleteEmployeeByEmployeeId( employeeId );
					break;
					

				case 4:
					System.out.println("Enter Employee Id to Update Name and Salary of existing Employee ");
					employeeId = scanner.nextInt();
					
					System.out.println("Enter New Name");
					name = scanner.next();
					
					System.out.println("Enter New Salary");
					salary = scanner.nextDouble();
					
					employee = new Employee(employeeId, name, salary);
					
					updateEmployee(employee);
					
					break;
					

				case 5:
					System.out.println("Enter Employee Id to Update Name and Salary of existing Employee using Merge ");
					employeeId = scanner.nextInt();
					
					System.out.println("Enter New Name");
					name = scanner.next();
					
					System.out.println("Enter New Salary");
					salary = scanner.nextDouble();
					
					employee = new Employee(employeeId, name, salary);
					
					updateEmployeeWithMerge(employee);
					
					break;
					
				default:
					System.out.println("Invalid Choice");
					break;
			}
			System.out.println("Do you want to continue?");
			continueChoice = scanner.next();
		} while ( continueChoice.equals("yes") );

		

	}
	
	public static void getEmployeeByEmployeeId(int employeeId)
	{
		//1. Create EnityManager Object		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		//2. Get employee from database
		Employee employee = entityManager.find(Employee.class, employeeId);
		if( employee != null )
			System.out.println(employee);
		else
			System.out.println("Invalid EmployeeId.");
		
		//3. Close EntityManager
		entityManager.close();
	}
	
	public static void addNewEmployee(Employee employee)
	{
		/**
		 * Steps to follow 
		 *		1. Create EnityManager Object		
				2. Create Transaction Object
				3. Start Transaction		
				4. Save Employee Object into Database Table		
				5. Commit Transaction		
				6. Close EntityManager 
		 */
		
		//1. Create EnityManager Object		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		//2. Create Transaction Object
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		//3. Start Transaction
		entityTransaction.begin();
		
		//4. Save Employee Object into Database Table
		
		entityManager.persist(employee);
		
		//5. Commit Transaction
		entityTransaction.commit();
		
		//6. Close EntityManager
		entityManager.close();
		
		System.out.println("Employee is Created with employeeID : "+employee.getEmployeeId());
	}


	public static void deleteEmployeeByEmployeeId(int employeeId)
	{
		//1. Create EnityManager Object		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		//2. Create Transaction Object
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		
		//3. Get employee from database
		Employee employee = entityManager.find(Employee.class, employeeId);
		
		if( employee != null )
		{
			
			//4. Start Transaction
			entityTransaction.begin();
			
			//5. Delete Record
			entityManager.remove(employee);			
			System.out.println(employee);				
			

			//6. Commit Transaction
			entityTransaction.commit();
			
			System.out.println("Employee is Removed with employeeID : "+employee.getEmployeeId());
		}
		else
		{
			System.out.println("Invalid EmployeeId.");
		}
		
		
		//6. Close EntityManager
		entityManager.close();
		
		
	}
	
	public static void updateEmployee(Employee employee)
	{
		//1. Create EnityManager Object		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		//2. Create Transaction Object
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		
		//3. Get employee from database
		Employee existingEmployee = entityManager.find(Employee.class, employee.getEmployeeId());
		
		if( existingEmployee != null)
		{
			EntityTransaction enTransaction = entityManager.getTransaction();
			
			entityTransaction.begin();
			existingEmployee.setName(employee.getName());
			existingEmployee.setSalary(employee.getSalary());
			
			entityTransaction.commit();
			System.out.println("Employee updated Successfully!");			
		}
		else
		{
			System.out.println("Invalid EmployeeId.");
		}
		
		entityManager.clear();
		
	}
	
	
	
	public static void updateEmployeeWithMerge(Employee employee)
	{
		//1. Create EnityManager Object		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		//2. Create Transaction Object
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		
		//3. Get employee from database
		Employee existingEmployee = entityManager.find(Employee.class, employee.getEmployeeId());
		
		if( existingEmployee != null)
		{
			EntityTransaction enTransaction = entityManager.getTransaction();
			
			entityTransaction.begin();
						
			entityManager.merge(existingEmployee);
			
			entityTransaction.commit();
			System.out.println("Employee Merge and updated Successfully!");			
		}
		else
		{
			System.out.println("Invalid EmployeeId.");
		}
		
		entityManager.clear();
		
	}
	
}


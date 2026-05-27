package com.msedcl.main.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "employee_details_NEW")
public class Employee 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name ="employee_id")
	private int employeeId;
	
	@Column(name ="employee_name")
	private String employeeName;
	
	@Column(name ="salary")
	private double salary;
	
	
	//@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST) ///Update Record with new department ID
	@ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.MERGE)	//Update Record With existing DEPT ID	
	@JoinColumn(name = "department_id")
	private Department department;
	
	
	
	public Employee() {
		// TODO Auto-generated constructor stub
	}

	

	public Employee(int employeeId, String employeeName, double salary, Department department) {
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.salary = salary;
		this.department = department;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [employeeId=" + employeeId + ", employeeName=" + employeeName + ", salary=" + salary
				+ ", department=" + department + "]";
	}
	
	
	
}

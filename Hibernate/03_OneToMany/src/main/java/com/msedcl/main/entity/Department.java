package com.msedcl.main.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "DEPARTMENT_details")
public class Department 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DEPARTMENT_id")
	private int departmentId;
	
	@Column(name = "DEPARTMENT_name", length = 50, nullable = false)
	private String departmentName;
	
	/*
	//@OneToMany(cascade = CascadeType.ALL)		//Bydefault for One To Many  it is LAZY Loading
	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)		//Bydefault for One To Many  it is LAZY Loading
	@JoinColumn(name = "DEPARTMENT_id")
	private List<Employee> employeeList;
	
	
	public List<Employee> getEmployeeList() {
		return employeeList;
	}


	public void setEmployeeList(List<Employee> employeeList) {
		this.employeeList = employeeList;
	}
	
	

	public Department(int departmentId, String departmentName, List<Employee> employeeList) {
		super();
		this.departmentId = departmentId;
		this.departmentName = departmentName;
		///this.employeeList = employeeList;
	}

	*/
	
	
	
	
	
	public Department() {
		// TODO Auto-generated constructor stub
	}

	

	


	public Department(int departmentId, String departmentName) {
		super();
		this.departmentId = departmentId;
		this.departmentName = departmentName;
	}






	@Override
	public String toString() {
		return "Department [departmentId=" + departmentId + ", departmentName=" + departmentName + "]";
	}






	public int getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	
	
	
	

}

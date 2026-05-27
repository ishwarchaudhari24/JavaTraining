package com.msedcl.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.msedcl.main.domain.LoginDetails;
import com.msedcl.main.repository.LoginRepository;

//@Component
//@Service
public class LoginService 
{	
	
	//@Autowired		//Default Injection
	private LoginRepository loginRepository;
	
	// If @Autowired don't want to write then it should not called default constructor
	/*public LoginService() 
	{
		System.out.println("Default Constructor of LoginService is called.");
	}*/

	//@Autowired		//Parameter - Constructor Injection
	public LoginService(LoginRepository loginRepository) {
		super();
		this.loginRepository = loginRepository;
		System.out.println("Overloaded Constructor of LoginService is called.");
	}

	public LoginRepository getLoginRepository() 
	{
		System.out.println("getter method getLoginRepository() LoginService is called.");
		return loginRepository;
	}
	
	//@Autowired		//Setter Injection
	public void setLoginRepository(LoginRepository loginRepository) 
	{
		System.out.println("setter method setLoginRepository() LoginService is called.");
		this.loginRepository = loginRepository;
	}
	
	public boolean validateLoginDetails(LoginDetails loginDetails) 
	{
		return loginRepository.validateLoginDetails(loginDetails);
	}	

	public boolean addNewUser(LoginDetails loginDetails) 
	{
		return loginRepository.addNewUser(loginDetails);
	}

}

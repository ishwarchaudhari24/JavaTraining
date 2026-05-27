package com.msedcl.main.service;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.msedcl.main.domain.LoginDetails;

@Component
//@Scope(scopeName = "singleton")	//By default scope is "singleton" no need to mention annotation
@Scope(scopeName = "prototype") 	//If scope is prototype then object is created at the time of getBean(); 	

public class LoginService 
{
	public LoginService() 
	{
		System.out.println("Default Constructor of LoginService is called.");
	}
	public boolean validateLoginDetails(LoginDetails loginDetails) 
	{

		if
		( 
			loginDetails.getLoginId().equals("ISHWAR") && 
			loginDetails.getPassword().equals("Admin@123") 
		) 
		{
			return true;
		} 
		else
		{
			return false;
		}

	}

}

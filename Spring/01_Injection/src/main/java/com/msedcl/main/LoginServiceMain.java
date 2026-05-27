package com.msedcl.main;

import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.main.domain.LoginDetails;
import com.msedcl.main.service.LoginService;

public class LoginServiceMain {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Enter Login ID : ");
		String loginId = scanner.next();
		
		System.out.println("Enter Password : ");
		String password = scanner.next();
		
		scanner.close();
			
		LoginDetails loginDetails = new LoginDetails(loginId, password);
		
		//LoginService loginService = new LoginService(); 	//Traditional way object creation
		
		//The way get object from Spring
		System.out.println("------------------------Before Object Created---------------------------------");

		//If in Class LoginService scope is mentioned as "singleton" then object is created here.
		AnnotationConfigApplicationContext acpplcationContext = new AnnotationConfigApplicationContext("com.msedcl.main.service");
		
		System.out.println("------------------------After Object Created---------------------------------");
		
		LoginService loginService = acpplcationContext.getBean(LoginService.class);		//If scope is mentioned in Class LoginService as "prototype" then object is created here.
		
		
		if( loginService.validateLoginDetails(loginDetails) )
		{
			System.out.println("Welcome "+loginId+" !!!");			
		}
		else
		{
			System.out.println("Invalid Username and Password.");
		}
	}

}

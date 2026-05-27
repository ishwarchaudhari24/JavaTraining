package com.msedcl.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.main.config.SpringConfiguration;
import com.msedcl.main.config.SpringConfigurationUsingJavaConfiguration;
import com.msedcl.main.service.UserService;
import com.msedcl.main.service.UserServiceUsingJavaConfiguration;

public class UserMain 
{
	public static void main(String[] args) {
		System.out.println("main start");

		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(
				SpringConfigurationUsingJavaConfiguration.class);

		/*
		 * AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(
				SpringConfiguration.class);
		UserService userService = applicationContext.getBean(UserService.class);

		userService.createUser("Reema");

		
		*/
		
		UserServiceUsingJavaConfiguration userServiceUsingJavaConfiguration = applicationContext.getBean(UserServiceUsingJavaConfiguration.class);

		userServiceUsingJavaConfiguration.createUser("Reema");		

		applicationContext.close();

		
		System.out.println("main end");
	}
}

package com.msedcl.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.main.service.OrderService;

public class CustomerMain {

	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext("com.msedcl.main");
		
		OrderService orderService = applicationContext.getBean(OrderService.class);
		
		System.out.println(" Bill :"+ orderService.placeOrder() );
	}

}

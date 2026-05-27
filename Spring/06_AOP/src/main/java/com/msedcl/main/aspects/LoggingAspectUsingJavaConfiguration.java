package com.msedcl.main.aspects;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
public class LoggingAspectUsingJavaConfiguration 
{
	@Pointcut("execution(void com.msedcl.main.service.UserServiceUsingJavaConfiguration.createUser(String))")
	void logging()
	{
		
	}

	/*
	//@Before("execution(void com.msedcl.main.service.UserService.createUser(String))")
	//@Before("execution(* com.msedcl.main.service.*.*(..))")
	@Before("logging()")			//Pointcut
	public void logBefore() 
	{
		System.out.println("[Before] advice is called");
	}
	
	//@After("execution(void com.msedcl.main.service.UserService.createUser(String))")
	//@Before("execution(* com.msedcl.main.service.*.*(..))")
	@After("logging()")		//Pointcut
	public void logAfter() 
	{
		System.out.println("[After] advice is called");
	}
	
	*/

	
	@Before("logging()")			//Pointcut
	public void logBefore(JoinPoint joinpoint) 
	{
		System.out.println("[Before] advice is called for method ::"+joinpoint.getSignature().getName());
		System.out.println("[Before] advice is called for method ::"+joinpoint.getArgs()[0]);
		//System.out.println("[Before] advice is called for method ::"+joinpoint.getArgs()[4]); //This will create exception : Index 1 out of bounds for length 1 
	}
	

	
	@Before("logging()")			//Pointcut
	public void logBeforeZ(JoinPoint joinpoint) 
	{
		System.out.println("[Before Z] advice is called for method ::"+joinpoint.getSignature().getName());
		System.out.println("[Before Z] advice is called for method ::"+joinpoint.getArgs()[0]);
		//System.out.println("[Before] advice is called for method ::"+joinpoint.getArgs()[4]); //This will create exception : Index 1 out of bounds for length 1 
	}
	@Before("logging()")			//Pointcut
	public void logBeforeX(JoinPoint joinpoint) 
	{
		System.out.println("[Before X] advice is called for method ::"+joinpoint.getSignature().getName());
		System.out.println("[Before X] advice is called for method ::"+joinpoint.getArgs()[0]);
		//System.out.println("[Before] advice is called for method ::"+joinpoint.getArgs()[4]); //This will create exception : Index 1 out of bounds for length 1 
	}
	@Before("logging()")			//Pointcut
	public void logBeforeY(JoinPoint joinpoint) 
	{
		System.out.println("[Before Y] advice is called for method ::"+joinpoint.getSignature().getName());
		System.out.println("[Before Y] advice is called for method ::"+joinpoint.getArgs()[0]);
		//System.out.println("[Before] advice is called for method ::"+joinpoint.getArgs()[4]); //This will create exception : Index 1 out of bounds for length 1 
	}
	
	
	@After("logging()")		//Pointcut
	public void logAfter(JoinPoint joinpoint) 
	{
		System.out.println("[After] advice is called for method ::"+joinpoint.getSignature().getName());
	}
	
	
	//This is called before @Before and After @After
	@Around("logging()")			//proceedingJoinPoint
	public void logAround( ProceedingJoinPoint proceedingJoinPoint ) throws Throwable 
	{
		System.out.println("[Around] advice is called before execution Start ::"+proceedingJoinPoint.getSignature().getName());
		
		//Call actual functionality 
		proceedingJoinPoint.proceed();
		
		System.out.println("[Around] advice is called after execution Start ::"+proceedingJoinPoint.getSignature().getName());
	}
	
	
}



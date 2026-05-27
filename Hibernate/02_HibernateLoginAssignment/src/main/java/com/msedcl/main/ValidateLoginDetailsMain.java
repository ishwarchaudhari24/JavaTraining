package com.msedcl.main;

import java.util.Scanner;


import com.msedcl.main.entity.Login;
import com.msedcl.main.util.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class ValidateLoginDetailsMain 
{
	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int loginId;
		
		System.out.println("Enter Login ID :");			
		loginId = scanner.nextInt();					
		
		Login loginObj = getLoginDetailsByLoginId( loginId );
		
		if( loginObj != null )
		{
			if(loginObj.getStatus_cd().equals("Active"))
			{
			
				System.out.println(loginObj);	
				
				System.out.println("Enter Password :");			
				String password = scanner.next();
				
				if( password.equals( loginObj.getPassword() ) )
				{
					System.out.println("Login Successfully!!!");
				}
				else
				{
					updateLoginFailedCount(loginObj);
					int loginAttemptLeft = loginObj.getMax_invalid_login_count() - loginObj.getInvalid_login_count();
					System.out.println("Invalid login Password, you have "+loginAttemptLeft+" attempt left.");
				}
			}
			else
			{
				System.out.println("User is Blocked. Contact to Administrator.");
			}
			
		}
		else
		{
			System.out.println("Invalid login ID.");
		}
		
				
	}
	
	public static Login getLoginDetailsByLoginId(int loginId)
	{
		//1. Create EnityManager Object		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		//2. Get employee from database
		Login loginObj = entityManager.find(Login.class, loginId);
		
		//3. Close EntityManager
		entityManager.close();
		return loginObj;
	}
	
	public static void updateLoginFailedCount( Login login )
	{
		//1. Create EnityManager Object		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		
		
		
		//3. Get employee from database
		Login loginObj = entityManager.find(Login.class, login.getLoginId());
		
		if( loginObj != null)
		{
			//2. Create Transaction Object
			EntityTransaction entityTransaction = entityManager.getTransaction();
			
			entityTransaction.begin();
			
			loginObj.setInvalid_login_count( login.getInvalid_login_count() + 1 );
			
			if(loginObj.getInvalid_login_count() >= 3 )
			{
				loginObj.setStatus_cd("Blocked");
			}
			
			entityTransaction.commit();
			System.out.println("Login Details updated Successfully!");			
		}
		else
		{
			System.out.println("Invalid Login ID.");
		}
		
		entityManager.close();
		
	}
	
	

}

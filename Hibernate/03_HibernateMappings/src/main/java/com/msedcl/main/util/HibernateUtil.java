package com.msedcl.main.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class HibernateUtil 
{
	//In Entire project only one EntityManagerFactory which will produce and manage all EntityManager Objects,
	//which will perform CRUD Operations.
	private static final EntityManagerFactory ENTITY_MANAGER_FACTORY = 
			Persistence.createEntityManagerFactory("hibernate-mapping");
	
	
	public static EntityManager getEntityManager()
	{
		return ENTITY_MANAGER_FACTORY.createEntityManager();
		
	}
	

}

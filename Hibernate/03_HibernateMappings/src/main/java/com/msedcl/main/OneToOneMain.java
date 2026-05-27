package com.msedcl.main;



import com.msedcl.main.entity.Address;
import com.msedcl.main.entity.User;
import com.msedcl.main.util.HibernateUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class OneToOneMain {

	public static void main(String[] args) 
	{
		//select();
		//insert();
		//update();
		//merge();
		//remove();
		//detach();
		refresh();
	}
	
	public static void select() 
	{
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		User user = entityManager.find(User.class, 1);
		//System.out.println(user);
		System.out.println(user.getName());	//
		System.out.println(user.getAddress().getCity());	//
		entityManager.close();
		
	}
	
	public static void insert()
	{
		Address address = new Address(0,"Navi Mumbai", "412321");
		User user = new User(0,"Rahul", address);
		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		entityManager.persist(user);
		entityTransaction.commit();
		entityManager.close();
	}
	

	public static void update()
	{
		//Address address = new Address(0,"Navi Mumbai", "412321");
		//User user = new User(0,"Rahul", address);
		
		
		
		EntityManager entityManager = HibernateUtil.getEntityManager();
		User existingUser = entityManager.find(User.class, 1);
		
		//existingUser.setName("ISHWAR CHAUDHARI");
		//existingUser.getAddress().setCity("JALGAON");
		
		EntityTransaction entityTransaction = entityManager.getTransaction();
		entityTransaction.begin();
		//entityManager.persist(existingUser);		//Working
		//entityManager.merge(existingUser);		//Working

		existingUser.setName("ISHWAR");			//Working
		existingUser.getAddress().setCity("NEW JALGAON");		//Working
		
		entityTransaction.commit();
		entityManager.close();
	}
	
	public static void merge()
	{
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		//fetch object
		User existingUser = entityManager.find(User.class, 1);
		System.out.println("Objecy Fetched.");
		System.out.println(existingUser);
		entityManager.close();
		
		System.out.println("Entity Manager Closed and object is in detached state.");
		
		//At this point existingUser Object is in Detached State.
		
		existingUser.setName("ISHWAR CHAUDHARI");			//
		existingUser.getAddress().setCity("JALGAON");		//
		System.out.println("Modified the Detached Object");
		System.out.println(existingUser);
		System.out.println("Check The DB Table Values");
		
		/*
		 * Following Code generate Expection
		 * Exception in thread "main" jakarta.persistence.EntityExistsException: Detached entity passed to persist: com.msedcl.main.entity.User
		 */
		/*EntityManager entityManagerNew = HibernateUtil.getEntityManager(); 
		EntityTransaction entityTransactionNew = entityManagerNew.getTransaction();
		entityTransactionNew.begin();
		entityManagerNew.persist(existingUser);
		entityTransactionNew.commit();
		entityManagerNew.close();
		*/
		
		EntityManager entityManagerNew = HibernateUtil.getEntityManager(); 
		EntityTransaction entityTransactionNew = entityManagerNew.getTransaction();
		entityTransactionNew.begin();
		entityManagerNew.merge(existingUser);
		entityTransactionNew.commit();
		entityManagerNew.close();
		
		System.out.println("Check The DB Table Values");
		
	}
	
	public static void remove()
	{
		EntityManager entityManager = HibernateUtil.getEntityManager();
		
		User existingUser = entityManager.find(User.class, 6);
				
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		entityTransaction.begin();
		
		entityManager.remove(existingUser);
		
		entityTransaction.commit();
		
		entityManager.close();		
		
	}
	
	public static void detach()
	{
		//detach = Remove entity from persistence context
		//Which means Hibernate stops tracking object changes.
		
		EntityManager entityManager = HibernateUtil.getEntityManager();
				
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		entityTransaction.begin();
		
		User existingUser = entityManager.find(User.class, 2);
		System.out.println("existingUser : "+existingUser);		//Here existingUser is persistence object.
				
		System.out.println("Before detached existingUser : "+existingUser);		//Here existingUser is persistence object.
		
		entityManager.detach(existingUser);
		
		System.out.println("After detached existingUser : "+existingUser);		//Here existingUser is detached object.
		
		existingUser.setName("ISHWAR");
		existingUser.getAddress().setCity("MUMBAI");
		
		
		entityTransaction.commit();		
		entityManager.close();
		
		System.out.println("After changes into detached existingUser : "+existingUser);		//Here existingUser is detached object.
		
		
	}
	
	public static void refresh()
	{
		//refresh
		//Object loaded in Java - from DB
		//Object may be updated externally - from DB		
		
		EntityManager entityManager = HibernateUtil.getEntityManager();
				
		EntityTransaction entityTransaction = entityManager.getTransaction();
		
		entityTransaction.begin();
		
		User existingUser = entityManager.find(User.class, 2);		
		System.out.println("Before Refresh existingUser : "+existingUser);
		
		existingUser.setName("ISHWAR CHAUDHARI");
		existingUser.getAddress().setCity("MUMBAI");
		
		System.out.println("After Changes existingUser : "+existingUser);
		
		System.out.println("Refresh Called.");
		
		entityManager.refresh(existingUser);
		//entityManager.refresh(existingUser.getAddress());
		
		System.out.println("After Refresh Changes existingUser : "+existingUser);
		
		entityTransaction.commit();		
		entityManager.close();		
		
	}
	
	
	

}

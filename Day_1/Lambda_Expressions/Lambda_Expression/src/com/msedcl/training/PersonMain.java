package com.msedcl.training;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import com.msedcl.training.lambda.Condition;
import com.msedcl.training.lambda.LastNameStartsWithG;
import com.msedcl.training.lambda.Person;
import com.msedcl.training.lambda.SortByLastName;

public class PersonMain {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Person person1 = new Person("Vivek","Gohil" , 36);		
		Person person2 = new Person("Trupti","Acharekar" , 38);
		Person person3 = new Person("Samarth","Patil" , 10);
		Person person4 = new Person("Gurubux","Gill" , 30);
		
		//Storing person objects into List
		List<Person> peopleList = Arrays.asList(person1,person2,person3,person4);
		
		//Printing All persons from list.
		System.out.println("List of Person:");	
		for (Person person : peopleList) 
		{
			//System.out.println( person.toString() );
			System.out.println( person );	//No need to call toString()
		}
		
		//Without Lambda Express
		//1. Sort this list by Last Name using comparator
		peopleList.sort( Comparator.comparing( Person::getFirstName ) );
		
		//2. Create a method to print all elements from the Sorted List
			System.out.println("Sorted By First Name List of Person:");		
			printSortedListByLastName( peopleList );
			
			//Using Comparator Interface with Separate Class
			System.out.println("Sorted By Last Name List of Person:");
			SortByLastName byLastName = new SortByLastName();
			peopleList.sort(byLastName);			
			printAll(peopleList);
			
			
		
			
		//3. Create a method that prints
		//all people having last name beginning with G
		
			System.out.println("Print By Last Name Starts with G List of Person:");
			printStartsWithG(peopleList);
			

			System.out.println("Print By Last Name Starts with G List of Person Using Condition Interface:");
			Condition condition = new LastNameStartsWithG();
			printStartsWithGUsingCondition(peopleList,condition);
		

	}
	
	public static void printSortedListByLastName(List<Person> peopleList)
	{
		for (Person person : peopleList ) 
		{
			
			//System.out.println( person.toString() );
			System.out.println( person );	//No need to call toString()
		}
	}
	
	public static void printAll(List<Person> peopleList)
	{
		for (Person person : peopleList ) 
		{
			
			//System.out.println( person.toString() );
			System.out.println( person );	//No need to call toString()
		}
	}
	
	public static void printStartsWithG(List<Person> peopleList)
	{
		for (Person person : peopleList ) 
		{
			if(person.getLastName().startsWith("G"))
			//System.out.println( person.toString() );
					System.out.println( person );	//No need to call toString()
		}
	}
	
	public static void printStartsWithGUsingCondition (List<Person> peopleList, Condition condition)
	{
		for (Person person : peopleList ) 
		{
			if(condition.test(person))			
					System.out.println( person );	
		}
	}
	

	public static void printEndsWithL(List<Person> peopleList)
	{
		for (Person person : peopleList ) 
		{
			if(person.getFirstName().endsWith("L"))
			{			
				System.out.println( person );	//No need to call toString()
			}
		}
	}
	

}

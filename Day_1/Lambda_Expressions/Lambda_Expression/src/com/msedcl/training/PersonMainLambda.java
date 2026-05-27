package com.msedcl.training;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

import com.msedcl.training.lambda.Condition;
import com.msedcl.training.lambda.Person;

public class PersonMainLambda {

	public static void main(String[] args) {
		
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
				
				//1. Using Lambda Expression
				Comparator<Person> sortByLastName = (p1, p2) -> p1.getLastName().compareTo( p2.getLastName() );
				peopleList.sort(sortByLastName);
				System.out.println("------------------------------------------------------");
				System.out.println("Done Sorting by Last Name");
				//printAll(peopleList);
				printConditionally( peopleList , (p) -> true);  //Always true and prints all the objects without condition
				
				peopleList.sort( (p1, p2) -> p1.getLastName().compareTo( p2.getLastName() ) );
				
				System.out.println("------------------------------------------------------");
				System.out.println("Done Sorting by Last Name");
				printAll(peopleList);
				
				System.out.println("------------------------------------------------------");
				System.out.println("Lambda Expression Done Sorting by Last Name Starts With G");
				/*printStartsWithGUsingCondition(peopleList, (p) -> {
					if(p.getLastName().startsWith("G"))
						return true;
					else 
						return false;
							
				});
				*/
				
				printConditionally( peopleList, (p) -> p.getLastName().startsWith("G") );
				

				System.out.println("------------------------------------------------------");
				System.out.println("Lambda Expression Done Sorting by Last Name ends With l");
				/*printStartsWithGUsingCondition(peopleList, (p) -> {
					if(p.getLastName().endsWith("l"))
						return true;
					else 
						return false;
							
				});
				*/
				
				printConditionally( peopleList, (p) -> p.getLastName().endsWith("l") );
				
				
				//By using java Predicate
				System.out.println("------------------------------------------------------");
				System.out.println("Predicate :: Lambda Expression Done Sorting by Last Name Starts With G");
				/*printStartsWithGUsingCondition(peopleList, (p) -> {
					if(p.getLastName().startsWith("G"))
						return true;
					else 
						return false;
							
				});
				*/
				
				printConditionallyWithPredicate( peopleList, (p) -> p.getLastName().startsWith("G") );
				

				//By using java Predicate
				System.out.println("------------------------------------------------------");
				System.out.println("Predicate :: Lambda Expression Done Sorting by Last Name ends With l");
				/*printStartsWithGUsingCondition(peopleList, (p) -> {
					if(p.getLastName().endsWith("l"))
						return true;
					else 
						return false;
							
				});
				*/
				
				printConditionallyWithPredicate( peopleList, (p) -> p.getLastName().endsWith("l") );
				
				
				
				//---------
				
				System.out.println("------------------------------------------------------");
				System.out.println("Done Sorting by Last Name");				
				printConditionallyWithPredicateAndConsumer( peopleList , (p) -> true, (p) -> System.out.println(p));  //Always true and prints all the objects without condition
				
				
				
				System.out.println("------------------------------------------------------");
				System.out.println("Lambda Expression Done Sorting by Last Name Starts With G");
				printConditionallyWithPredicateAndConsumer( peopleList, (p) -> p.getLastName().startsWith("G"), 
						(p) -> System.out.println(p.getLastName()) );
				

				System.out.println("------------------------------------------------------");
				System.out.println("Lambda Expression Done Sorting by Last Name ends With l");
				printConditionallyWithPredicateAndConsumer( peopleList, (p) -> p.getLastName().endsWith("l"), 
						(p) -> System.out.println(p.getLastName()) );
								
				
				
				

	}

	public static void printAll(List<Person> peopleList)
	{
		for (Person person : peopleList ) 
		{
			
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
	
	

	public static void printConditionally (List<Person> peopleList, Condition condition)
	{
		for (Person person : peopleList ) 
		{
			if(condition.test(person))			
					System.out.println( person );	
		}
	}
	


	public static void printConditionallyWithPredicate (List<Person> peopleList, Predicate<Person> condition)
	{
		for (Person person : peopleList ) 
		{
			if(condition.test(person))			
					System.out.println( person );	
		}
	}
	


	public static void printConditionallyWithPredicateAndConsumer (List<Person> peopleList, Predicate<Person> condition, Consumer<Person> consumer)
	{
		for (Person person : peopleList ) 
		{
			if(condition.test(person))			
					//System.out.println( person );
				consumer.accept(person);
		}
	}
}


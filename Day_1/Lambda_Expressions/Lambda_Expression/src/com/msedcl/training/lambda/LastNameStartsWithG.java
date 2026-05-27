package com.msedcl.training.lambda;

public class LastNameStartsWithG implements Condition 
{
	@Override
	public boolean test(Person person) 
	{
		if(person.getLastName().startsWith("G"))
			return true;
		else
			return false;
	}

}

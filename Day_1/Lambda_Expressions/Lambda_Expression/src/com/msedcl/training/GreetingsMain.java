package com.msedcl.training;

import com.msedcl.training.lambda.GoodAfternoon;
import com.msedcl.training.lambda.GoodMorning;
import com.msedcl.training.lambda.Greetings;

public class GreetingsMain {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
//		GoodMorning goodMorning = new GoodMorning();		
//		goodMorning.greet();
		
		Greetings greetings = null;
		
		greetings = new GoodMorning();
		greetings.greet();
		
		
		greetings = new GoodAfternoon();
		greetings.greet();
		
		
		//Lambda Expression
		greetings = () -> {
			System.out.println("Good Evening");
		};
		greetings.greet();
		

	}

}

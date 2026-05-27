package com.msedcl.training;

import com.msedcl.training.lambda.Addition;
import com.msedcl.training.lambda.Calculations;

public class CalulationsMain 
{
	public static void main(String[] args) 
	{
		Calculations calculations = null;
		
		calculations = new Addition();
		double additionResult = calculations.doCalculations(10, 20);
		System.out.println("Addition Result : "+additionResult);
		
		//Using Lambda Functions Calling
		//double substractionResult 
		
		calculations = (double numberOne, double numberTwo ) -> {
			return numberOne - numberTwo;
		};
		double substractionResult = calculations.doCalculations(20, 10);
		System.out.println("Substraction Result : "+substractionResult);
		

		calculations = (double numberOne, double numberTwo ) -> {
			return numberOne * numberTwo;
		};
		double multiplicationResult = calculations.doCalculations(20, 10);
		System.out.println("Multiplication Result : "+multiplicationResult);
		


		calculations = (double numberOne, double numberTwo ) -> {
			return numberOne / numberTwo;
		};
		double divisionResult = calculations.doCalculations(20, 10);
		System.out.println("DivisionResult Result : "+divisionResult);
		
		
		//Simpler Version of Lambda Expression
		calculations = (a , b ) -> a * b;		
		System.out.println("With short version of Lambda Expression: Multiplication Result : "+calculations.doCalculations(20, 10));
		
		calculations = (a , b ) -> a / b;		
		System.out.println("With short version of Lambda Expression: DivisionResult Result : "+calculations.doCalculations(20, 10));
		
	}

	
}

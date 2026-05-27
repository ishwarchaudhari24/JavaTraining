package com.msedcl.training;

import com.msedcl.training.lambda.Addition;
import com.msedcl.training.lambda.Calculations;

public class CalculationsMainV2 {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub

		//1.
		Calculations calculations = null;
//		calculations = new Addition();
//		printResult(calculations, 10,20);
		
		//2.
		printResult(new Addition(),10,20 );
		
		//3. With Lambda Expression
		printResult( (a,b) -> a + b, 10 , 20 );
		
		printResult( (a,b) -> a - b, 10 , 20 );
		
		printResult( (a,b) -> a * b, 10 , 20 );
		
		printResult( (a,b) -> a / b, 10 , 20 );
		
	}
	
	public static void printResult(Calculations calculations, double numberOne, double numberTwo)
	{
		double result = calculations.doCalculations(numberOne, numberTwo);
		System.out.println("Result of "+numberOne+" and "+numberTwo +" is : "+result);
	}

}

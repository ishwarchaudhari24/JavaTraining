package com.msedcl.training;

import java.util.Scanner;

import com.msedcl.training.lambda.CalculateBill;
import com.msedcl.training.lambda.Calculations;

public class CalculateBillMain {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		//double quantity = 10;
		//double gstRate = 0.18;
		
		CalculateBill calculate = null;
		
		//double result = calculate.doCalculateBillWithGST(quantity, gstRate) / 100;
		
		//Scanner scanner = new Scanner(System.in);
		
		//System.out.println("Enter Bumber of Units : ");
		//double quantity = scanner.nextDouble();
		
		printResult( (quantity, ratePerQuantity, gstRate) -> quantity * ratePerQuantity * gstRate, 10 , 8, 0.18 );
		///System.out.println(" Result : "+result);
		
		

	}

	public static void printResult(CalculateBill calculate, double quantity, double ratePerQuantity , double gstPercentage)
	{
		double result = calculate.doCalculateBillWithGST(quantity, ratePerQuantity, gstPercentage);
		System.out.println("Result is");
		System.out.println("Units : "+quantity);
		System.out.println("ratePerQuantity : "+ratePerQuantity);
		System.out.println("gstPercentage : "+gstPercentage);
		System.out.println("TOTAL : "+result);
		
	}

}

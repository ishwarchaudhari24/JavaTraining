package com.msedcl.main;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.msedcl.main.entity.Product;
import com.msedcl.main.service.ProductService;
import com.msedcl.main.service.ProductServiceImpl;



public class ProductMain {

	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext("com.msedcl.main");
		
		ProductService productService = applicationContext.getBean( ProductServiceImpl.class );
		
		
		Scanner scanner = new Scanner(System.in);
		int employeeId, choice;
		String name, continueChoice;
		double salary;

		do 
		{
			System.out.println("Menu");
			System.out.println("1. Add New Product");			
			//System.out.println("2. List of all Product");
			System.out.println("3. Search Product by Name");
			System.out.println("Enter your choice");
			choice = scanner.nextInt();
			switch (choice) 
			{
				case 1:
					System.out.println("Enter Product Name");
					name = scanner.next();
					System.out.println("Enter Product Price");
					salary = scanner.nextDouble();
					Product product = new Product(0, name, salary);
					if(productService.addNewProduct(product) != null )
					{
						System.out.println("New product Added Successfully!");
						System.out.println("product ID :: "+product.getProductId());
					}					
					break;
					
				
				/*case 2:
					System.out.println("List of all Employees");
					List<Employee> employeeList = employeeService.getAllProductListByName(name)
					employeeList.forEach(e -> System.out.println(e) );
					
					break;*/
					

				case 3:
					System.out.println("Enter Name of existing product to serach : ");					
					name = scanner.next();
					List productList = productService.getAllProductListByName(name);
					productList.forEach(e -> System.out.println(e) );
					
					break;

				
					
				default:
					System.out.println("Invalid Choice");
					break;
			}
			System.out.println("Do you want to continue?");
			continueChoice = scanner.next();
		} while ( continueChoice.equals("yes") );

		scanner.close();
		applicationContext.close();

	}

}

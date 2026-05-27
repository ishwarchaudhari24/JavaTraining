package com.msedcl.main.service;

import java.util.List;


import com.msedcl.main.entity.Product;

public interface ProductService 
{
		
		//Add new Product 
		Product addNewProduct(Product product);
		

		//List of all Product search by Name
		List<Product> getAllProductListByName(String name);
		
		
		

}

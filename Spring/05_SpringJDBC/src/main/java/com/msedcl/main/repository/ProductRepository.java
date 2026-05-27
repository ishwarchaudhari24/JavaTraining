package com.msedcl.main.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.msedcl.main.entity.Product;


public interface ProductRepository 
{
	//Add new product 
	Product addNewProduct(Product product);
	
	//List of all product search by Name
	List<Product> getAllProductListByName(String name);
	

}

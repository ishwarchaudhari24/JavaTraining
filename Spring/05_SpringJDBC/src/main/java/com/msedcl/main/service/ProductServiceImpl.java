package com.msedcl.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.msedcl.main.entity.Product;
import com.msedcl.main.repository.ProductRepository;
import com.msedcl.main.repository.ProductRepositoryImpl;

@Service
public class ProductServiceImpl implements ProductService
{
	private ProductRepository productRepository;
	
	

	public ProductServiceImpl(ProductRepository productRepository) {
		super();
		this.productRepository = productRepository;
	}
	

	@Override
	public Product addNewProduct(Product Product) 
	{
		return productRepository.addNewProduct(Product);
	}


	@Override
	public List<Product> getAllProductListByName(String name) 
	{
		return productRepository.getAllProductListByName(name);
	}


}

package com.msedcl.main.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


import com.msedcl.main.entity.Product;

@Repository
public class ProductRepositoryImpl implements ProductRepository 
{	
	//@Autowired  //Instead of this parameterised constructor is called.  
	private JdbcTemplate jdbcTemplate;
	
	private static final String ADD_NEW_PRODUCT_SQL = "INSERT INTO PRODUCT_DETAILS(PRODUCT_name,PRICE) values(?,?)";
	
	private static final String SELECT_PRODUCT_BY_PRODUCT_NAME_SQL = "SELECT * FROM PRODUCT_DETAILS WHERE PRODUCT_name = ?";
	
	
	
	public ProductRepositoryImpl(JdbcTemplate jdbcTemplate) 
	{
		super();
		System.out.println("ProductRepositoryImpl : Parametrised Consructor ProductRepositoryImpl(JdbcTemplate jdbcTemplate)  is Called. ");
		this.jdbcTemplate = jdbcTemplate;
	}
	
	@Override
	@Transactional
	public Product addNewProduct(Product product)	
	{
		int rowsInserted = jdbcTemplate.update( ADD_NEW_PRODUCT_SQL, product.getName(), product.getPrice() );
		
		if( rowsInserted > 0 )
		{
			System.out.println("EmployeeRepositoryImpl : addNewProduct() ::  rowsInserted : "+rowsInserted);
			return product;
		}
		else
			return null;
		
	}

	public List<Product> getAllProductListByName(String productName) 
	{
		return (List<Product>) jdbcTemplate.query
				(
						SELECT_PRODUCT_BY_PRODUCT_NAME_SQL, 
						(rs, rowCount) -> new Product 
							(
								rs.getInt(1),
								rs.getString(2),
								rs.getDouble(3)
							),productName 
				);
	}



}




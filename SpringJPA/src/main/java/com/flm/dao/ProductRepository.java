package com.flm.dao;

import org.hibernate.type.TrueFalseConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flm.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer>{
	@Query("select p from Product p where p.productId=:id")
	public Product getProductById(int id);
	
	@Query(nativeQuery = true, value="select * from products where productname=:productName")
	public Product getProductByName(String productName);
}

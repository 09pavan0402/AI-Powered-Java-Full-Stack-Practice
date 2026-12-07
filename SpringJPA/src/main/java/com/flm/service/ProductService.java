package com.flm.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.flm.dao.ProductRepository;
import com.flm.model.Product;

@Component
public class ProductService {
	@Autowired
	ProductRepository productRepository;
	public void saveProducts() {
		Product product=new Product("AC", 50000);
		productRepository.save(product);
	}
}

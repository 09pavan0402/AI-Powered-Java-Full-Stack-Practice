package com.flm.service;

import java.util.List;
import java.util.Optional;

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
	public Product getProductById() {
//		Optional<Product> productOptional = productRepository.findById(1);
//		Product product = productOptional.get();
		Product product = productRepository.getProductById(1);
		return product;
	}
	public Product getProductByName() {
		return productRepository.getProductByName("AC");
	}
	public List<Product> getAllProducts() {
		
		return productRepository.findAll();
	}
	public void deleteProduct() {
		Product product =new Product( null, 0);
		productRepository.delete(product);
	}
	public Product updateProduct() {
        Product product = productRepository.findById(1).get();

        product.setProductPrice(2000);

        return productRepository.save(product);
    }
}

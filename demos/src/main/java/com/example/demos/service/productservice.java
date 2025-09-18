package com.example.demos.service;

//import java.util.ArrayList;
//import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demos.model.Product;
import com.example.demos.repository.productrepo;

@Service
public class productservice {
   
	private final productrepo repository;
	
	@Autowired
	public productservice(productrepo repository) {
		super();
		this.repository = repository;
	}
	public List<Product> getAllProduct(){
		return repository.findAll();
	}
	
	public Product addProduct(Product product) {
		return repository.save(product);
	}
	
	
	
}

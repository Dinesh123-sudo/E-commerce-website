package com.example.demos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demos.model.Product;
import com.example.demos.service.productservice;

@RestController
@RequestMapping("/api/product")
@CrossOrigin("http://localhost:3000")
public class productcontroller {
	
	private final productservice service;
    
	@Autowired
	public productcontroller(productservice service) {
		super();
		this.service = service;
	}
	@GetMapping
	public List<Product> showProduct(){
		return service.getAllProduct();
	}
	
	@PostMapping
	public Product createProduct(@RequestBody Product product) {
		
		return service.addProduct(product) ;
	}
	
	
}

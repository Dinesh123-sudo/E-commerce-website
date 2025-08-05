package com.example.demos.controller;

//import java.util.Arrays;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demos.model.product;
import com.example.demos.service.productservice;

@RestController
public class productcontroller {
    
	
	private productservice service;
	public productcontroller() {
		
	}
	@Autowired
	public productcontroller(productservice service) {
		this.service = service;
	}

	@RequestMapping("/products")
	public List<product> showproduct() {       
		return service.getproduct();
		
	}
	
	@RequestMapping("/products/{proId}")
	public product getproId( @PathVariable int proId) {
		
		return service.getproductbyId(proId);
	}
	
	@PostMapping("/products")
	public void addpro(@RequestBody product prod) {
	   service.addproduct(prod);	
	}
	
	@PutMapping("/products")
	public void updatepro( @RequestBody product pro) {
		service.updateproduct(pro);
	}
	@DeleteMapping("/productsid/{proId}")
	public void deletepro(@PathVariable int proId) {
		
		service.deleteproduct(proId);
	}
	
	
}

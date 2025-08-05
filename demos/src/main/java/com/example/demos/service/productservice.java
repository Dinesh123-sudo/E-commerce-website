package com.example.demos.service;

//import java.util.ArrayList;
//import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demos.model.product;
import com.example.demos.repository.productrepo;

@Service
public class productservice {
   
	@Autowired
	productrepo repo;
	//private List<product> pro=new ArrayList<>();
	//public productservice() {
	//	pro.add(new product(3,"vivo",63233));
	//	pro.add(new product(1,"samsung",633));
		//pro.add(new product(2,"oppo",63233));
	//}
  
	public List<product> getproduct(){
		return repo.findAll();
	}
	
	public product getproductbyId(int produc) {
		
		return repo.findById(produc).orElse(new product(produc, null, produc));
	}
    
	
	public void addproduct(product pro) {
		repo.save(pro);
	}
	
	
	public void updateproduct(product pro) {
		repo.save(pro);
	}
	public void deleteproduct(int proId) {
		// TODO Auto-generated method stub
		repo.deleteById(proId);
		
	}
}

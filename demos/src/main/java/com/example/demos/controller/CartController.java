package com.example.demos.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demos.dto.CartitemRequest;
import com.example.demos.model.Cart;
import com.example.demos.service.CartService;

@RestController
@RequestMapping
@CrossOrigin(origins="http://localhost:3000")
public class CartController {
    
	private CartService service;

	public CartController(CartService service) {
		super();
		this.service = service;
	}
	
	@PostMapping("/add")
	public ResponseEntity<Cart> addToCart(@RequestBody CartitemRequest cartitem){
		
		Cart cart=service.addToCart(cartitem.getId(),cartitem.getQuantity());
		return new ResponseEntity<>(cart,HttpStatus.CREATED);
	}
	
	@GetMapping
	public List<Cart> getallcart(){
		return service.getAllCart();
	}
}

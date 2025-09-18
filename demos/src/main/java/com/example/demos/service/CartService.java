package com.example.demos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demos.model.Cart;
import com.example.demos.model.Product;
import com.example.demos.repository.CartRepository;
import com.example.demos.repository.productrepo;

@Service
public class CartService {
   
	private final productrepo prodrepo;
	private final CartRepository cartrepo;
	public CartService(productrepo prodrepo, CartRepository cartrepo) {
		super();
		this.prodrepo = prodrepo;
		this.cartrepo = cartrepo;
	}
	
	public Cart addToCart(Long productId,int quant) {
		
		Product pro=prodrepo.findById(productId).orElseThrow(()->new RuntimeException("No pro"));
		
		Cart newcart=new Cart(pro,quant);
		return cartrepo.save(newcart);
	}
	
	public List<Cart> getAllCart(){
		return cartrepo.findAll();
	}
}

package com.example.demos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demos.model.Cart;

public interface CartRepository extends JpaRepository<Cart,Long> {

	@SuppressWarnings("unchecked")
	Cart save(Cart newcart);

}

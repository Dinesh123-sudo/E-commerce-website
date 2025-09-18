package com.example.demos.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demos.model.Product;

@Repository
public interface productrepo extends JpaRepository<Product,Integer> {

	Optional<Product> findById(Long productId);

}

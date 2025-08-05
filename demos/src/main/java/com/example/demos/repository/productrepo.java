package com.example.demos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demos.model.product;

@Repository
public interface productrepo extends JpaRepository<product,Integer> {

}

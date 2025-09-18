package com.example.demos.model;

import org.springframework.stereotype.Component;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Component
@Entity
public class Product {
    
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Long id;
	String name,description,img;
	Integer rating,stock;
	Long price;
	
	
	public Product() {

	}

	public Product(Long id, String name, String description, String img, Integer rating, Integer stock, Long price) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.img = img;
		this.rating = rating;
		this.stock = stock;
		this.price = price;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getImg() {
		return img;
	}
	public void setImg(String img) {
		this.img = img;
	}
	public Integer getRating() {
		return rating;
	}
	public void setRating(Integer rating) {
		this.rating = rating;
	}
	public Integer getStock() {
		return stock;
	}
	public void setStock(Integer stock) {
		this.stock = stock;
	}
	public Long getPrice() {
		return price;
	}
	public void setPrice(Long price) {
		this.price = price;
	}
	
	
}

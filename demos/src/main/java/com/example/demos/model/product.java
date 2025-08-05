package com.example.demos.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Component
@Entity
public class product {
    
	@Id
	private int proId;
	private String proName;
	private int proprice;
	
	
	public product() {
		
	}
	public product(int proId, String proName, int proprice) {
		this.proId = proId;
		this.proName = proName;
		this.proprice = proprice;
	}
	public int getProId() {
		return proId;
	}
	public String getProName() {
		return proName;
	}
	public int getProprice() {
		return proprice;
	}

	@Override
	public String toString() {
		return "product [proId=" + proId + ", proName=" + proName + ", proprice=" + proprice + "]";
	}
	
	
	 
}

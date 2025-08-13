package com.example.ecommerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
// Entity - The Java Class/Bean that will be mapped to the Data base using ORM
// ORM - Object Relational Mapping 
// Object - (class, property, methods) Relational (Table, Query, Table Mapping)
//Mapping

@Entity
public class Product {

	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY) // Autoincrement and Uni
	private Long id ;
	private String name;
	private String description;
	private Double price;
	private int quantity;
	public Long getId() {
		return id;
	}
	
	// Getters and Setters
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
	public Double getPrice() {
		return price;
	}
	public void setPrice(Double price) {
		this.price = price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	
}

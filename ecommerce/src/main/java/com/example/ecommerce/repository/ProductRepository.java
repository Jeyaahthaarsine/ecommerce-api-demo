package com.example.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.model.Product;

//My repository will get all the functions from JpaRepository
//The first argument inside <> will be your Entity name
//the second argument inside <> will be the ID data type
// the theory term is generic (can refer to book as well)
public interface ProductRepository extends JpaRepository<Product,Long>{
	
	//It knows I want to open up select * from products where name LIKE ''
	List<Product>findByName(String Name);
	
	//It will be mapped to select * from products where price <= 100
	List<Product>findByPriceLessThanEqual(double price);
}
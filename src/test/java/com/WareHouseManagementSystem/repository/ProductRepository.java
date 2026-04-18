package com.WareHouseManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.WareHouseManagementSystem.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
	
}
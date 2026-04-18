package com.WareHouseManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.WareHouseManagementSystem.entity.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
	
}
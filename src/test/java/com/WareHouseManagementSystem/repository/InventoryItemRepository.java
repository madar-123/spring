package com.WareHouseManagementSystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.WareHouseManagementSystem.entity.InventoryItem;
import com.WareHouseManagementSystem.entity.Product;
import com.WareHouseManagementSystem.entity.StorageBin;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long>  {
	Optional<InventoryItem> findByProductAndStorageBin(Product product, StorageBin storageBin);
}
package com.WareHouseManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.WareHouseManagementSystem.entity.StorageBin;

public interface StorageBinRepository extends JpaRepository<StorageBin, Long> {
}